package com.kemalkeskin.customer_service.core.exception;

import java.util.Map;

public class ValidationErrors extends ProblemDetails {

    private Map<String,String>errors;

    public ValidationErrors(String message, Map<String, String> errors) {
        super(message);
        this.errors = errors;
    }

    public ValidationErrors(String message) {
        super(message);
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }
}
