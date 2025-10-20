package com.pi.MapWebService.Repository;

import com.pi.MapWebService.Model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CityRepository extends JpaRepository<City, String> {
    public Optional<City> findByCityName(String cityName);
}

