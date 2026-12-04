package com.ynov.banking.infrastructure.driven.jdbc;

import com.github.f4b6a3.ulid.Ulid;
import com.ynov.banking.domain.model.Client;
import com.ynov.banking.domain.port.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class JdbcClientRepository implements ClientRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    private static final RowMapper<Client> MAPPER = (rs, rowNum) -> {
        return new Client(
                Ulid.from(rs.getString("id")),
                rs.getString("firstname"),
                rs.getString("lastname")
        );
    };

    @Override
    public List<Client> findAll() {
        return jdbcTemplate.query("SELECT * FROM client", MAPPER);
    }

    @Override
    public void save(Client client) {
        jdbcTemplate.update(
                "INSERT INTO client (id, firstname, lastname) VALUES (:id, :firstname, :lastname)",
                Map.of(
                        "id", client.id().toString(),
                        "firstname", client.firstname(),
                        "lastname", client.lastname()
                )
        );
    }

    @Override
    public boolean existBy(String firstName, String lastName) {
        String sql = "SELECT COUNT(*) FROM client WHERE firstname = :firstname AND lastname = :lastname";
        Integer count = jdbcTemplate.queryForObject(
                sql,
                Map.of("firstname", firstName, "lastname", lastName),
                Integer.class
        );
        return count != null && count > 0;
    }

    @Override
    public boolean existById(String id) {
        String sql = "SELECT COUNT(1) FROM client WHERE id = :id";
        Integer count = jdbcTemplate.queryForObject(
                sql,
                Map.of("id", id),
                Integer.class
        );
        return count != null && count > 0;
    }
}
