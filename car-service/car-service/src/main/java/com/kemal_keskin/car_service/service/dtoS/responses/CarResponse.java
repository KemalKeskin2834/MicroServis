package com.kemal_keskin.car_service.service.dtoS.responses;

import com.kemal_keskin.car_service.model.Car;
import com.kemal_keskin.car_service.model.Model;

public class CarResponse {

    private int id;

    private int modelYear;

    private String plate;

    private double dailyPrice;

    private boolean status;

    private String modelName;


    public CarResponse() {
    }

    public CarResponse(int id, int modelYear, String plate, double dailyPrice, String modelName,boolean status) {
        this.id = id;
        this.modelYear = modelYear;
        this.plate = plate;
        this.dailyPrice = dailyPrice;
        this.modelName = modelName;
        this.status=status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public String getPlate() {
        return plate.toUpperCase();
    }

    public void setPlate(String plate) {
        this.plate = plate;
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

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }
}
