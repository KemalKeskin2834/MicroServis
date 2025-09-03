package com.kemalkeskin.rent_service.service.dtoS.requests;

import java.time.LocalDate;

public class CreateRentRequest {

    private Integer carId;

    private Integer customerId;

    private LocalDate rentDate;

    public CreateRentRequest() {
    }

    public CreateRentRequest(Integer carId, Integer customerId, LocalDate rentDate) {
        this.carId = carId;
        this.customerId = customerId;
        this.rentDate = rentDate;
    }

    public Integer getCarId() {
        return carId;
    }

    public void setCarId(Integer carId) {
        this.carId = carId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate =rentDate;
    }
}
