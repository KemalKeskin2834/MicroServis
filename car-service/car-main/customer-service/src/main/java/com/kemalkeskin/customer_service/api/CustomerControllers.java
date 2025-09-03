package com.kemalkeskin.customer_service.api;

import com.kemalkeskin.customer_service.service.abstracts.CustomerService;
import com.kemalkeskin.customer_service.service.dtoS.requests.CustomerRequest;
import com.kemalkeskin.customer_service.service.dtoS.responses.CustomerResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/customers")
@RestController
public class CustomerControllers {

    private CustomerService customerService;

    @Autowired
    public CustomerControllers(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<CustomerResponse> listCustomer(){return customerService.listCustomer();}

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CustomerResponse getById(@PathVariable int id){return customerService.getById(id);}

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void saveCustomer(@RequestBody @Valid CustomerRequest customerRequest){this.customerService.saveCustomer(customerRequest);}

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateCustomer(@PathVariable int id,@RequestBody @Valid CustomerRequest customerRequest){this.customerService.updateCustomer(id,customerRequest);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteById(@PathVariable int id){this.customerService.deleteById(id);}
}
