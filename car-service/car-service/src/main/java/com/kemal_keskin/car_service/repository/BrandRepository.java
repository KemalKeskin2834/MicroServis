package com.kemal_keskin.car_service.repository;

import com.kemal_keskin.car_service.model.Brand;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<Brand,Integer> {


   boolean existsByBrandName(String brandName);
}
