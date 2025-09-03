package com.kemalkeskin.rent_service.client;

import com.kemalkeskin.rent_service.service.dtoS.responses.CustomerClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "customers",url = "http://localhost:8082")
public interface CustomerServiceClient {

    @RequestMapping(method = RequestMethod.GET, value = ("/api/customers/{id}"))
    CustomerClientResponse getById(@PathVariable int id);
}
