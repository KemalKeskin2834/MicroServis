package com.kemal_keskin.car_service.service.abstracts;

import com.kemal_keskin.car_service.service.dtoS.requests.BrandRequest;
import com.kemal_keskin.car_service.service.dtoS.responses.BrandResponse;

import java.util.List;

public interface BrandService {

    List<BrandResponse> listBrands();

    BrandResponse getById(int id);

    void addBrand(BrandRequest brandRequest);

    void updateBrand(int id,BrandRequest brandRequest);

    void delete(int id);

}
