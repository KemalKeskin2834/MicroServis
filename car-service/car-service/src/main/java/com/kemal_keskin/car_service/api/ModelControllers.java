package com.kemal_keskin.car_service.api;

import com.kemal_keskin.car_service.service.abstracts.ModelService;
import com.kemal_keskin.car_service.service.dtoS.requests.ModelRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.ModelResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/models")
@RestController
public class ModelControllers {

    private ModelService modelService;

    @Autowired
    public ModelControllers(ModelService modelService) {
        this.modelService = modelService;
    }
    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<ModelResponse> listModels(){return modelService.listModels();}

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ModelResponse getById(@PathVariable int id){return modelService.getById(id);}

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void addModel(@RequestBody @Valid ModelRequest modelRequest){this.modelService.addModel(modelRequest);}

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateModel(@PathVariable int id, @RequestBody @Valid ModelRequest modelRequest){this.modelService.updateModel(id,modelRequest);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable int id){this.modelService.delete(id);}
}
