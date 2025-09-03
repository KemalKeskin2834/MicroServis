package com.kemal_keskin.car_service.repository;

import com.kemal_keskin.car_service.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car,Integer> {

    boolean existsByPlate(String plate);


}
