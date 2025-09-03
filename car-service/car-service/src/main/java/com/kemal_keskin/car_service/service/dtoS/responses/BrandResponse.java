package com.kemal_keskin.car_service.service.dtoS.responses;

public class BrandResponse {

    private int id;
    private String brandName;

    public BrandResponse() {
    }

    public BrandResponse(String brandName,int id) {
        this.id=id;
        this.brandName = brandName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }
}
