package com.kemal_keskin.car_service.core.exception;

import java.util.Map;

public class ValidationErrors extends MyProblemDetails {

    private Map<String,String>errors;

    public ValidationErrors() {
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }
}
