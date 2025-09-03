package com.kemalkeskin.rent_service.client;

import com.kemalkeskin.rent_service.service.dtoS.responses.CarClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "car-service",url = "http://localhost:8081")
public interface CarServiceClient {


    @GetMapping("/api/cars/{id}")
    CarClientResponse getById(@PathVariable("id") int id);

    @PutMapping("/api/cars/updateStatus/{id}")
    void updateStatus(@PathVariable int id,@RequestParam boolean input);



}
