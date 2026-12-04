package com.ynov.banking.domain.model;

import java.util.Date;

public record ErrorResponse(
        int status,
        String error,
        String message,
        Date timestamp
) {
    public ErrorResponse(int status, String error, String message) {
        this(status, error, message, new Date());
    }
}
