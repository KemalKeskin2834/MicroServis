package com.kemal_keskin.car_service.core.mapper;

import com.kemal_keskin.car_service.model.Brand;
import com.kemal_keskin.car_service.service.dtoS.responses.BrandResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-25T23:24:55+0300",
    comments = "version: 1.6.0, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class BrandMapperImpl implements BrandMapper {

    @Override
    public BrandResponse response(Brand brand) {
        if ( brand == null ) {
            return null;
        }

        BrandResponse brandResponse = new BrandResponse();

        brandResponse.setBrandName( brand.getBrandName() );

        return brandResponse;
    }

    @Override
    public List<BrandResponse> listBrands(List<Brand> brands) {
        if ( brands == null ) {
            return null;
        }

        List<BrandResponse> list = new ArrayList<BrandResponse>( brands.size() );
        for ( Brand brand : brands ) {
            list.add( response( brand ) );
        }

        return list;
    }
}
