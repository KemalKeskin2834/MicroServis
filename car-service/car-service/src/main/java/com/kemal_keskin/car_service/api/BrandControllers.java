package com.kemal_keskin.car_service.api;

import com.kemal_keskin.car_service.service.abstracts.BrandService;
import com.kemal_keskin.car_service.service.dtoS.requests.BrandRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.BrandResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/brands")
@RestController
public class BrandControllers {

    private BrandService brandService;

    @Autowired
    public BrandControllers(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<BrandResponse> listBrands(){return brandService.listBrands();}

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BrandResponse getById(@PathVariable int id){return brandService.getById(id);}

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void addBrand(@RequestBody @Valid BrandRequest brandRequest){brandService.addBrand(brandRequest);}

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateBrand(@PathVariable int id,@RequestBody @Valid BrandRequest brandRequest){this.brandService.updateBrand(id,brandRequest);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable int id){this.brandService.delete(id);}
}
