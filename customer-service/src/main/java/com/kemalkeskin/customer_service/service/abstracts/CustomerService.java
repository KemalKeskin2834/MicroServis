package com.kemalkeskin.customer_service.service.abstracts;


import com.kemalkeskin.customer_service.model.Customer;
import com.kemalkeskin.customer_service.service.dtoS.requests.CustomerRequest;
import com.kemalkeskin.customer_service.service.dtoS.responses.CustomerResponse;

import java.util.List;

public interface CustomerService {

    List<CustomerResponse>listCustomer();

    CustomerResponse getById(int id);

    void saveCustomer(CustomerRequest customerRequest);

    void updateCustomer(int id,CustomerRequest customerRequest);

    void deleteById(int id);
}
