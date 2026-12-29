package com.markethub.dto;

import java.util.List;
import java.util.Map;

public class ErrorResponse {

    private final String message;

    private final Map<String, List<String>> errors;

    public ErrorResponse(String message, Map<String, List<String>> errors) {
        this.message = message;
        this.errors = errors;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, List<String>> getErrors() {
        return errors;
    }
}
