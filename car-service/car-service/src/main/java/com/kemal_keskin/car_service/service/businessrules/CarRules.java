package com.kemal_keskin.car_service.service.businessrules;

import com.kemal_keskin.car_service.core.exception.BusinessException;
import com.kemal_keskin.car_service.core.utility.ErrorMessage;
import com.kemal_keskin.car_service.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CarRules {

    private CarRepository carRepository;

    @Autowired
    public CarRules(CarRepository carRepository) {
        this.carRepository = carRepository;
    }


    public void checkFoundId(int id){
        if(carRepository.findById(id).isEmpty()){
            throw new BusinessException(ErrorMessage.foundNotId);
        }
    }

    public void existsByPlate(String plate){
        if(carRepository.existsByPlate(plate)){
            throw new BusinessException(ErrorMessage.existsPlateError);
        }
    }

    public void dailyPriceControl(double dailyPrice){

        if(dailyPrice<1000){
            throw new BusinessException(ErrorMessage.carDailyPriceError);
        }
    }

    public void modelYearControl(int modelYear){

        int year=LocalDate.now().getYear();
        if(modelYear>year){
            throw new BusinessException(ErrorMessage.modelYearError);
        }
    }


}
