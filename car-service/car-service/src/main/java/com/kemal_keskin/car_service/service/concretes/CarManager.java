package com.kemal_keskin.car_service.service.concretes;

import com.kemal_keskin.car_service.model.Car;
import com.kemal_keskin.car_service.model.Model;
import com.kemal_keskin.car_service.repository.CarRepository;
import com.kemal_keskin.car_service.repository.ModelRepository;
import com.kemal_keskin.car_service.service.abstracts.CarService;
import com.kemal_keskin.car_service.service.businessrules.CarRules;
import com.kemal_keskin.car_service.service.dtoS.requests.CarRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.CarResponse;
import com.kemal_keskin.car_service.service.dtoS.responses.ResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CarManager implements CarService {

    private CarRepository carRepository;
    private ModelRepository modelRepository;
    private CarRules carRules;

    @Autowired
    public CarManager(CarRepository carRepository,ModelRepository modelRepository,CarRules carRules) {
        this.carRepository = carRepository;
        this.modelRepository=modelRepository;
        this.carRules=carRules;
    }

    @Override
    public List<CarResponse> listCars() {
        return carRepository.findAll().stream().map(ResponseMapper::carResponseMapper).toList();
    }

    @Override
    public CarResponse getById(int id) {
        this.carRules.checkFoundId(id);
        return carRepository.findById(id).map(ResponseMapper::carResponseMapper).get();
    }

    @Override
    public void addCar(CarRequest carRequest) {
        this.carRules.dailyPriceControl(carRequest.getDailyPrice());
        this.carRules.existsByPlate(carRequest.getPlate());
        this.carRules.modelYearControl(carRequest.getModelYear());
        Car car=new Car();
        car.setPlate(carRequest.getPlate());
        car.setDailyPrice(carRequest.getDailyPrice());
        car.setStatus(carRequest.isStatus());
        car.setModelYear(carRequest.getModelYear());

        Model model=modelRepository.findById(carRequest.getModelId()).orElseThrow();
        car.setModel(model);

        this.carRepository.save(car);
    }

    @Override
    public void updateCar(int id, CarRequest carRequest) {

        this.carRules.checkFoundId(id);
        this.carRules.dailyPriceControl(carRequest.getDailyPrice());
        this.carRules.existsByPlate(carRequest.getPlate());
        this.carRules.modelYearControl(carRequest.getModelYear());


        Car car=this.carRepository.findById(id).get();

        car.setPlate(carRequest.getPlate());
        car.setDailyPrice(carRequest.getDailyPrice());
        car.setStatus(carRequest.isStatus());
        car.setModelYear(carRequest.getModelYear());

        Model model=modelRepository.findById(carRequest.getModelId()).orElseThrow();
        car.setModel(model);

        this.carRepository.save(car);

    }

    @Override
    public void delete(int id) {
        this.carRules.checkFoundId(id);
        this.carRepository.deleteById(id);
    }

    @Override
    public double dailyPrice(int id) {

        Car car=carRepository.findById(id).get();
        double carDailyPrice=car.getDailyPrice();
        return carDailyPrice;
    }

    @Override
    public void updateStatus(int id,boolean input) {
        this.carRules.checkFoundId(id);
        Car car=this.carRepository.findById(id).get();
        car.setStatus(input);
        this.carRepository.save(car);
    }
}
