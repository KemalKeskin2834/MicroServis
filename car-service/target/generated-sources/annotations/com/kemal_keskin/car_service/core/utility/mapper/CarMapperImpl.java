package com.kemal_keskin.car_service.core.utility.mapper;

import com.kemal_keskin.car_service.model.Car;
import com.kemal_keskin.car_service.service.dtoS.responses.CarResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-25T18:52:21+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class CarMapperImpl implements CarMapper {

    @Override
    public CarResponse response(Car car) {
        if ( car == null ) {
            return null;
        }

        CarResponse carResponse = new CarResponse();

        carResponse.setId( car.getId() );
        carResponse.setModelYear( car.getModelYear() );
        carResponse.setPlate( car.getPlate() );
        carResponse.setDailyPrice( car.getDailyPrice() );
        carResponse.setStatusDescription( car.getStatusDescription() );

        return carResponse;
    }
}
