package com.kemal_keskin.car_service.service.concretes;

import com.kemal_keskin.car_service.model.Brand;
import com.kemal_keskin.car_service.model.Model;
import com.kemal_keskin.car_service.repository.BrandRepository;
import com.kemal_keskin.car_service.repository.ModelRepository;
import com.kemal_keskin.car_service.service.abstracts.ModelService;
import com.kemal_keskin.car_service.service.businessrules.ModelRules;
import com.kemal_keskin.car_service.service.dtoS.requests.ModelRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.ModelResponse;
import com.kemal_keskin.car_service.service.dtoS.responses.ResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelManager implements ModelService {

    private ModelRepository modelRepository;
    private BrandRepository brandRepository;
    private ModelRules modelRules;

    @Autowired
    public ModelManager(ModelRepository modelRepository,BrandRepository brandRepository,ModelRules modelRules) {
        this.modelRepository = modelRepository;
        this.brandRepository=brandRepository;
        this.modelRules=modelRules;
    }

    @Override
    public List<ModelResponse> listModels() {
        return modelRepository.findAll().stream().map(ResponseMapper::modelResponseMapper).toList();
    }

    @Override
    public ModelResponse getById(int id) {
        this.modelRules.checkFoundId(id);
        return modelRepository.findById(id).map(ResponseMapper::modelResponseMapper).get();
    }

    @Override
    public void addModel(ModelRequest modelRequest) {
        this.modelRules.existsByModelName(modelRequest.getModelName());
        Model model=new Model();
        model.setModelName(modelRequest.getModelName());

        Brand brand=brandRepository.findById(modelRequest.getBrandId()).orElseThrow();
        model.setBrand(brand);

        this.modelRepository.save(model);
    }

    @Override
    public void updateModel(int id, ModelRequest modelRequest) {
        this.modelRules.checkFoundId(id);
        this.modelRules.existsByModelName(modelRequest.getModelName());
        Model model=this.modelRepository.findById(id).get();
        model.setModelName(modelRequest.getModelName());

        Brand brand=brandRepository.findById(modelRequest.getBrandId()).orElseThrow();
        model.setBrand(brand);

        this.modelRepository.save(model);

    }

    @Override
    public void delete(int id) {
        this.modelRules.checkFoundId(id);
        this.modelRepository.deleteById(id);
    }


}
