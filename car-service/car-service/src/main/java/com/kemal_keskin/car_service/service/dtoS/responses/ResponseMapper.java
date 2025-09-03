package com.kemal_keskin.car_service.service.dtoS.responses;

import com.kemal_keskin.car_service.model.Brand;
import com.kemal_keskin.car_service.model.Car;
import com.kemal_keskin.car_service.model.Model;

public class ResponseMapper {

    public static CarResponse carResponseMapper(Car car){
        CarResponse carResponse=new CarResponse();
        carResponse.setId(car.getId());
        carResponse.setDailyPrice(car.getDailyPrice());
        carResponse.setPlate(car.getPlate());
        carResponse.setStatus(car.isStatus());
        carResponse.setModelName(car.getModel().getModelName());
        carResponse.setModelYear(car.getModelYear());
        return  carResponse;
    }

    public static BrandResponse brandResponseMapper(Brand brand){

        BrandResponse  brandResponse=new BrandResponse();
        brandResponse.setId(brand.getId());
        brandResponse.setBrandName(brand.getBrandName());
        return brandResponse;
    }

    public static ModelResponse modelResponseMapper(Model model){
        ModelResponse modelResponse=new ModelResponse();
        modelResponse.setId(model.getId());
        modelResponse.setModelName(model.getModelName());
        modelResponse.setBrandName(model.getBrand().getBrandName());
        return modelResponse;
    }
}
