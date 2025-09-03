package com.kemalkeskin.rent_service.service.dtoS.responses;

public class CarClientResponse {

    private int id;

    private double dailyPrice;

    private boolean status;

    public CarClientResponse() {
    }

    public CarClientResponse(int id, double dailyPrice) {
        this.id = id;
        this.dailyPrice = dailyPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }



    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isStatus() {
        return status;
    }
}
