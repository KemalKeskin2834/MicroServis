package com.kemal_keskin.car_service.service.concretes;

import com.kemal_keskin.car_service.core.utility.ErrorMessage;
import com.kemal_keskin.car_service.model.Brand;
import com.kemal_keskin.car_service.repository.BrandRepository;
import com.kemal_keskin.car_service.service.abstracts.BrandService;
import com.kemal_keskin.car_service.service.businessrules.BrandRules;
import com.kemal_keskin.car_service.service.dtoS.requests.BrandRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.BrandResponse;
import com.kemal_keskin.car_service.service.dtoS.responses.ResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrandManager implements BrandService {

    private BrandRepository brandRepository;
    private BrandRules brandRules;

    @Autowired
    public BrandManager(BrandRepository brandRepository,BrandRules brandRules) {
        this.brandRepository = brandRepository;
        this.brandRules=brandRules;

    }

    @Override
    public List<BrandResponse> listBrands() {

        return brandRepository.findAll().stream().map(ResponseMapper::brandResponseMapper).collect(Collectors.toList());
    }

    @Override
    public BrandResponse getById(int id) {
        this.brandRules.checkFoundId(id);
        return brandRepository.findById(id).map(ResponseMapper::brandResponseMapper).get();
    }

    @Override
    public void addBrand(BrandRequest brandRequest) {
        this.brandRules.existsByBrandName(brandRequest.getBrandName());
        Brand brand=new Brand();
        brand.setBrandName(brandRequest.getBrandName());
        this.brandRepository.save(brand);
    }

    @Override
    public void updateBrand(int id, BrandRequest brandRequest) {
        this.brandRules.checkFoundId(id);
        this.brandRules.existsByBrandName(brandRequest.getBrandName());
        Brand brand=this.brandRepository.findById(id).get();
        brand.setBrandName(brandRequest.getBrandName());
        this.brandRepository.save(brand);

    }

    @Override
    public void delete(int id) {
        this.brandRules.checkFoundId(id);
        this.brandRepository.deleteById(id);
    }
}
