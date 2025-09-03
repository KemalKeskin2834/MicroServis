package com.kemalkeskin.rent_service.repository;

import com.kemalkeskin.rent_service.model.Rent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentRepository extends JpaRepository<Rent,Integer> {
}
