package com.kemal_keskin.car_service.service.abstracts;

import com.kemal_keskin.car_service.service.dtoS.requests.CarRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.CarResponse;

import java.util.List;

public interface CarService {

    List<CarResponse>listCars();

    CarResponse getById(int id);

    void addCar(CarRequest carRequest);

    void updateCar(int id,CarRequest carRequest);

    void delete(int id);

    double dailyPrice(int id);

    void updateStatus(int id,boolean input);
}
