package com.kemal_keskin.car_service.api;

import com.kemal_keskin.car_service.service.abstracts.CarService;
import com.kemal_keskin.car_service.service.dtoS.requests.CarRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.CarResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/cars")
@RestController
public class CarControllers {

    private CarService carService;

    @Autowired
    public CarControllers(CarService carService) {
        this.carService = carService;
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<CarResponse> listCars(){
        return carService.listCars();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CarResponse getById(@PathVariable int id){
        return carService.getById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void addCar(@RequestBody @Valid  CarRequest carRequest){
        this.carService.addCar(carRequest);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateCar(@PathVariable int id, @RequestBody @Valid CarRequest carRequest){
        this.carService.updateCar(id,carRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable int id){
        this.carService.delete(id);
    }

    @GetMapping("/dailyPrice/{id}")
    @ResponseStatus(HttpStatus.OK)
    public double dailyPrice(@PathVariable int id){
        return carService.dailyPrice(id);
    }

    @PutMapping("/updateStatus/{id}")
    //@ResponseStatus(HttpStatus.OK)
    public void updateStatus(@PathVariable int id,@RequestParam boolean input){
        this.carService.updateStatus(id,input);
    }
}
