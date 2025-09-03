package com.kemal_keskin.car_service.service.businessrules;

import com.kemal_keskin.car_service.core.exception.BusinessException;
import com.kemal_keskin.car_service.core.utility.ErrorMessage;
import com.kemal_keskin.car_service.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BrandRules {

    private BrandRepository brandRepository;

    @Autowired
    public BrandRules(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public void checkFoundId(int id){
       if(brandRepository.findById(id).isEmpty()){
           throw new BusinessException(ErrorMessage.foundNotId);
       }
    }

    public void existsByBrandName(String brandName){
        if(brandRepository.existsByBrandName(brandName)){
            throw new BusinessException(ErrorMessage.existingData);
        }
    }




}
