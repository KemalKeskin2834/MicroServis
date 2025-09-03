package com.kemal_keskin.car_service.core.exception;

public class MyProblemDetails {

    private String message;

    public MyProblemDetails() {
    }

    public MyProblemDetails(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
