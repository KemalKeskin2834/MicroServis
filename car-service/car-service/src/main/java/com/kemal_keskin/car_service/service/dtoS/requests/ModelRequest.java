package com.kemal_keskin.car_service.service.dtoS.requests;

import com.kemal_keskin.car_service.core.utility.StringNormalize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ModelRequest {

    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    @NotBlank
    @Size(min = 3,message = "the model name minumum character size 3 ")
    private String modelName;

    //@NotNull(message = "Not NUll")
    //@NotEmpty(message = "Not empty")
    private int BrandId;

    public ModelRequest() {
    }

    public ModelRequest(String modelName, int brandId) {
        this.modelName = modelName;
        BrandId = brandId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = StringNormalize.normalize(modelName);
    }

    public int getBrandId() {
        return BrandId;
    }

    public void setBrandId(int brandId) {
        BrandId = brandId;
    }
}
