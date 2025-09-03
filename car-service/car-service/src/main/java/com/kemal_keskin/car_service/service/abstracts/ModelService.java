package com.kemal_keskin.car_service.service.abstracts;

import com.kemal_keskin.car_service.service.dtoS.requests.ModelRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.ModelResponse;

import java.util.List;

public interface ModelService {

    List<ModelResponse> listModels();

    ModelResponse getById(int id);

    void addModel(ModelRequest modelRequest);

    void updateModel(int id,ModelRequest modelRequest);

    void delete(int id);
}
