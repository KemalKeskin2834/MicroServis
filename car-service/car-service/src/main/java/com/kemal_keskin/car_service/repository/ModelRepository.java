package com.kemal_keskin.car_service.repository;

import com.kemal_keskin.car_service.model.Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModelRepository extends JpaRepository<Model,Integer> {

    boolean existsByModelName(String modelName);
}
