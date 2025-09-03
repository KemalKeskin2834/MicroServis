package com.kemalkeskin.rent_service.api;

import com.kemalkeskin.rent_service.service.abstracts.RentService;
import com.kemalkeskin.rent_service.service.dtoS.requests.CreateRentRequest;
import com.kemalkeskin.rent_service.service.dtoS.requests.ReturnRentRequests;
import com.kemalkeskin.rent_service.service.dtoS.responses.RentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/rents")
@RestController
public class RentControllers {

    private RentService rentService;

    @Autowired
    public RentControllers(RentService rentService) {
        this.rentService = rentService;
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<RentResponse> listRents(){
        return rentService.listRents();
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void rentedCar(@RequestBody CreateRentRequest createRentRequests){
        this.rentService.rentedCar(createRentRequests);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void returnCar(@PathVariable int id, @RequestBody ReturnRentRequests returnRentRequests){
        this.rentService.returnCar(id,returnRentRequests);
    }
}
