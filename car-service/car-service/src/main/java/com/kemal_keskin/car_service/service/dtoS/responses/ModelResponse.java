package com.kemal_keskin.car_service.service.dtoS.responses;

public class ModelResponse {

    private int id;
    private String modelName;

    private String BrandName;

    public ModelResponse() {
    }

    public ModelResponse(int id,String modelName, String brandName) {
        this.id=id;
        this.modelName = modelName;
        BrandName = brandName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getBrandName() {
        return BrandName;
    }

    public void setBrandName(String brandName) {
        BrandName = brandName;
    }
}
