package com.kemalkeskin.rent_service.service.dtoS.mapper;

import com.kemalkeskin.rent_service.model.Rent;
import com.kemalkeskin.rent_service.service.dtoS.responses.RentResponse;

public class RentMapperResponse {

    public static RentResponse toRentResponse(Rent rent){

        RentResponse response=new RentResponse();
        response.setId(rent.getId());
        response.setCarId(rent.getCarId());
        response.setCustomerId(rent.getCustomerId());
        return response;
    }
}
