package com.kemalkeskin.rent_service.service.concretes;

import com.kemalkeskin.rent_service.client.CarServiceClient;
import com.kemalkeskin.rent_service.client.CustomerServiceClient;
import com.kemalkeskin.rent_service.model.Rent;
import com.kemalkeskin.rent_service.repository.RentRepository;
import com.kemalkeskin.rent_service.service.abstracts.RentService;
import com.kemalkeskin.rent_service.service.dtoS.mapper.RentMapperResponse;
import com.kemalkeskin.rent_service.service.dtoS.requests.CreateRentRequest;
import com.kemalkeskin.rent_service.service.dtoS.requests.ReturnRentRequests;
import com.kemalkeskin.rent_service.service.dtoS.responses.CarClientResponse;
import com.kemalkeskin.rent_service.service.dtoS.responses.CustomerClientResponse;
import com.kemalkeskin.rent_service.service.dtoS.responses.RentResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RentManager implements RentService {

    private RentRepository rentRepository;
    private CarServiceClient carServiceClient;
    private CustomerServiceClient customerServiceClient;

    public RentManager(RentRepository rentRepository,CarServiceClient carServiceClient,CustomerServiceClient customerServiceClient) {
        this.rentRepository = rentRepository;
        this.carServiceClient=carServiceClient;
        this.customerServiceClient=customerServiceClient;
    }


    @Override
    public List<RentResponse> listRents() {
        return rentRepository.findAll().stream().map(RentMapperResponse::toRentResponse).toList();
    }

    @Override
    public void rentedCar(CreateRentRequest createRentRequest) {
        CarClientResponse car=carServiceClient.getById(createRentRequest.getCarId());
        if (car == null || car.getId() == 0) {
            throw new RuntimeException("Car not found for id: " + createRentRequest.getCarId());
        }

        if (car.isStatus()){
            throw new RuntimeException("the car was not delivered");
        }



        CustomerClientResponse customer=customerServiceClient.getById(createRentRequest.getCustomerId());
        if (customer == null || customer.getId() == 0) {
            throw new RuntimeException("Customer not found for id: " + createRentRequest.getCustomerId());
        }

        Rent rent=new Rent();
        rent.setCarId(car.getId());
        rent.setCustomerId(customer.getId());
        if (createRentRequest.getRentDate() != null) {
            rent.setRentDate(createRentRequest.getRentDate());
        } else {
            rent.setRentDate(LocalDate.now());
        }

        rentRepository.save(rent);
       carServiceClient.updateStatus(createRentRequest.getCarId(),true);
    }

    @Override
    public void returnCar(int id, ReturnRentRequests returnRentRequests) {
        Rent rent=this.rentRepository.findById(id).orElseThrow(()->new RuntimeException("There is no car with this ID"));
        rent.setReturnDate(returnRentRequests.getReturnDate());

        rent.setTotalPrice(rent.getTotalRentalDay()*carServiceClient.getById(rent.getCarId()).getDailyPrice());

        this.rentRepository.save(rent);
        carServiceClient.updateStatus(rent.getCarId(), false);
    }


}
