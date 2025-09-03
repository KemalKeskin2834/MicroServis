package com.kemal_keskin.car_service.service.dtoS.requests;

import com.kemal_keskin.car_service.core.utility.StringNormalize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BrandRequest {

    @NotNull(message = "Not NUll")
    @NotEmpty(message = "Not empty")
    @NotBlank
    @Size(min = 3,message = "the brand name minumum character size 3 ")
    private String brandName;

    public BrandRequest() {
    }

    public BrandRequest(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName =  StringNormalize.normalize(brandName);
    }
}
