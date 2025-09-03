package com.kemal_keskin.car_service.service.dtoS.requests;

import com.kemal_keskin.car_service.core.utility.StringNormalize;
import jakarta.validation.constraints.*;


public class CarRequest {



    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    private int modelYear;


    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    @NotBlank
    @Size(min = 5,message = "the plate  minumum character size 5 ")
    private String plate;


    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    @Min(value = 1000,message = "The daily rental price of the car is a minimum of 1000 TL")
    private double dailyPrice;


    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    private boolean status;


    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    private int modelId;

    public CarRequest() {
    }

    public CarRequest(int modelYear, String plate, double dailyPrice, boolean status, int modelId) {
        this.modelYear = modelYear;
        this.plate = plate;
        this.dailyPrice = dailyPrice;
        this.status = status;
        this.modelId = modelId;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = StringNormalize.normalize(plate);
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

    public int getModelId() {
        return modelId;
    }

    public void setModelId(int modelId) {
        this.modelId = modelId;
    }

}

