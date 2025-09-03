package com.kemalkeskin.customer_service.service.dtoS.responses;

import com.kemalkeskin.customer_service.model.Customer;

public class CustomerResponseMapper {


    public static CustomerResponse customerResponse(Customer customer){
        CustomerResponse response=new CustomerResponse();
        response.setId(customer.getId());
        response.setFirstName(customer.getFirstName());
        response.setLastName(customer.getLastName());
        response.setNationalId(customer.getNationalId());
        response.setPhoneNumbers(customer.getPhoneNumbers());
        return response;
    }



}
