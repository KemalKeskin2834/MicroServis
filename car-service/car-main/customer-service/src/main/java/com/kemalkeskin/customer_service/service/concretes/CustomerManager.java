package com.kemalkeskin.customer_service.service.concretes;

import com.kemalkeskin.customer_service.model.Customer;
import com.kemalkeskin.customer_service.repository.ICustomerDal;
import com.kemalkeskin.customer_service.service.abstracts.CustomerService;
import com.kemalkeskin.customer_service.service.dtoS.requests.CustomerRequest;
import com.kemalkeskin.customer_service.service.dtoS.responses.CustomerResponse;
import com.kemalkeskin.customer_service.service.dtoS.responses.CustomerResponseMapper;
import com.kemalkeskin.customer_service.service.rules.CustomerBusinessRules;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerManager implements CustomerService {

    private ICustomerDal customerDal;
    private CustomerBusinessRules businessRules;


    @Autowired
    public CustomerManager(ICustomerDal customerDal,CustomerBusinessRules businessRules) {
        this.customerDal = customerDal;
        this.businessRules=businessRules;

    }

    @Override
    public List<CustomerResponse> listCustomer() {
        return customerDal.listCustomers().stream().map(CustomerResponseMapper::customerResponse).toList();
    }

    @Override
    public CustomerResponse getById(int id) {

        this.businessRules.checkFoundId(id);

        return customerDal.findById(id).map(CustomerResponseMapper::customerResponse).get();
    }

    @Override
    public void saveCustomer(CustomerRequest customerRequest) {

        this.businessRules.existsByNationalId(customerRequest.getNationalId());

        Customer customer=new Customer();
        customer.setFirstName(customerRequest.getFirstName());
        customer.setLastName(customerRequest.getLastName());
        customer.setNationalId(customerRequest.getNationalId());
        customer.setPhoneNumbers(customerRequest.getPhoneNumbers());
        customerDal.addCustomer(customer);
    }

    @Override
    public void updateCustomer(int id, CustomerRequest customerRequest) {

        this.businessRules.checkFoundId(id);
        this.businessRules.existsByNationalId(customerRequest.getNationalId());
        this.businessRules.existsByPhoneNumbers(customerRequest.getPhoneNumbers());

        Customer customerUpdate=customerDal.getById(id);
        customerUpdate.setFirstName(customerRequest.getFirstName());
        customerUpdate.setLastName(customerRequest.getLastName());
        customerUpdate.setNationalId(customerRequest.getNationalId());
        customerUpdate.setPhoneNumbers(customerRequest.getPhoneNumbers());
        customerDal.updateCustomer(customerUpdate);
    }

    @Override
    public void deleteById(int id) {
        this.businessRules.checkFoundId(id);
        this.customerDal.deleteById(id);
    }
}
