package com.kemal_keskin.car_service.service.businessrules;

import com.kemal_keskin.car_service.core.exception.BusinessException;
import com.kemal_keskin.car_service.core.utility.ErrorMessage;
import com.kemal_keskin.car_service.repository.ModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ModelRules {

    private ModelRepository modelRepository;

    @Autowired
    public ModelRules(ModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    public void checkFoundId(int id){
        if(modelRepository.findById(id).isEmpty()){
            throw new BusinessException(ErrorMessage.foundNotId);
        }
    }

    public void existsByModelName(String modelName){
        if(modelRepository.existsByModelName(modelName)){
            throw new BusinessException(ErrorMessage.existingData);
        }
    }
}
