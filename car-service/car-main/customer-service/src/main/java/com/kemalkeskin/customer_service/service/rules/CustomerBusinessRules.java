package com.kemalkeskin.customer_service.service.rules;

import com.kemalkeskin.customer_service.core.exception.BusinessException;
import com.kemalkeskin.customer_service.repository.ICustomerDal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerBusinessRules {

    private ICustomerDal customerDal;

    @Autowired
    public CustomerBusinessRules(ICustomerDal customerDal) {
        this.customerDal = customerDal;
    }

    public void checkFoundId(int id){
        if(customerDal.findById(id).isEmpty()){
            throw new BusinessException("Don't avaliable id ="+id);
        }
    }

    public void existsByNationalId(String nationalId){
        if(customerDal.existsByNationalId(nationalId)){
            throw  new BusinessException("this national id is avaliable, please  new input national id");
        }
    }

    public void existsByPhoneNumbers(String phoneNumbers){
        if(customerDal.existsByPhoneNumbers(phoneNumbers)){
            throw  new BusinessException("this phone Numbers is avaliable, please  new phone numbers");
        }
    }
}
