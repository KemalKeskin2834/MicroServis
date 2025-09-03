package com.kemalkeskin.rent_service.service.abstracts;

import com.kemalkeskin.rent_service.model.Rent;
import com.kemalkeskin.rent_service.service.dtoS.requests.CreateRentRequest;
import com.kemalkeskin.rent_service.service.dtoS.requests.ReturnRentRequests;
import com.kemalkeskin.rent_service.service.dtoS.responses.RentResponse;

import java.util.List;

public interface RentService {

    List<RentResponse>listRents();

    void rentedCar(CreateRentRequest createRentRequest);

    void returnCar(int id,ReturnRentRequests returnRentRequests);
}
