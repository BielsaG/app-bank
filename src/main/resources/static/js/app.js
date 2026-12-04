function getToken() {
    return localStorage.getItem('jwt');
}

function authHeaders() {
    const token = getToken();
    return token ? { 'Authorization': 'Bearer ' + token } : {};
}

function logout() {
    localStorage.removeItem('jwt');
    localStorage.removeItem('clientId');
    localStorage.removeItem('login');
    window.location.href = '/login';
}

function requireAuth() {
    if (!getToken()) {
        window.location.href = '/login';
        return false;
    }
    return true;
}

function authHeader() {
    return {
        isAuthenticated: false,
        login: '',

        init() {
            this.login = localStorage.getItem('login') || '';
            this.isAuthenticated = !!getToken();
        },

        logout
    };
}

async function getJson(url) {
    const response = await fetch(url, { headers: authHeaders() });
    if (response.status === 401 || response.status === 403) {
        logout();
        return null;
    }
    return response.json();
}

async function send(url, method, body) {
    const response = await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json', ...authHeaders() },
        body: JSON.stringify(body)
    });
    if (response.status === 401 || response.status === 403) {
        logout();
    }
    return response;
}

const api = {
    clients: {
        list: () => getJson('/api/clients')
    },
    accounts: {
        list: () => getJson('/api/accounts'),
        create: (account) => send('/api/accounts', 'POST', account)
    },
    stocks: {
        list: () => getJson('/api/stocks')
    }
};

function formatBalance(balanceCents) {
    return (Number(balanceCents) / 100).toLocaleString('fr-FR', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    }) + ' €';
}

function formatPrice(priceCents, currency) {
    return (Number(priceCents) / 100).toLocaleString('fr-FR', {
        style: 'currency',
        currency: currency
    });
}

function formatVariation(variation) {
    const value = Number(variation);
    return (value >= 0 ? '+' : '') + value.toFixed(2) + ' %';
}

function toAccountPayload(form) {
    return {
        name: form.name,
        type: form.type,
        balance: Math.round(Number(form.balance))
    };
}

function findClientName(clients, clientId) {
    const client = clients.find(c => c.id === clientId);
    return client ? client.lastname + ' ' + client.firstname : '';
}

function accountsPage() {
    return {
        clientId: '',
        clientName: '',
        accounts: [],
        form: {
            name: '',
            type: 'COURANT',
            balance: ''
        },

        init() {
            if (!requireAuth()) {
                return;
            }
            this.clientId = localStorage.getItem('clientId');
            this.loadClient();
            this.loadAccounts();
        },

        async loadClient() {
            const clients = await api.clients.list();
            if (clients) {
                this.clientName = findClientName(clients, this.clientId);
            }
        },

        async loadAccounts() {
            const data = await api.accounts.list();
            if (data) {
                this.accounts = data.accounts;
            }
        },

        async create() {
            await api.accounts.create(toAccountPayload(this.form));
            this.form.name = '';
            this.form.balance = '';
            await this.loadAccounts();
        },

        logout,
        formatBalance
    };
}

function stocksPage() {
    return {
        stocks: [],
        loading: true,

        init() {
            if (!requireAuth()) {
                return;
            }
            this.loadStocks();
        },

        async loadStocks() {
            const data = await api.stocks.list();
            if (data) {
                this.stocks = data;
            }
            this.loading = false;
        },

        logout,
        formatPrice,
        formatVariation
    };
}
