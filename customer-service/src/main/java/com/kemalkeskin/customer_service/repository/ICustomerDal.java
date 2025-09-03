package com.kemalkeskin.customer_service.repository;

import com.kemalkeskin.customer_service.model.Customer;

import java.util.List;
import java.util.Optional;

public interface ICustomerDal {

     List<Customer>listCustomers();

     Customer getById(int id);

     Optional<Customer>findById(int id);

     void addCustomer(Customer customer);

     void updateCustomer(Customer customer);

     void deleteById(int id);

     boolean existsByNationalId(String nationalId);

     boolean existsByPhoneNumbers(String phoneNumbers);

     boolean existsByNationalIdAndDifferentId(String nationalId, int id);

     boolean existsByPhoneNumbersAndDifferentId(String phoneNumbers, int id);
}
