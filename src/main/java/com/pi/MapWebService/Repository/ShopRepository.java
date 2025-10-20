package com.pi.MapWebService.Repository;

import java.util.List;
import com.pi.MapWebService.Model.City;
import com.pi.MapWebService.Model.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopRepository extends JpaRepository<Shop, String> {
    public List<Shop> findByCity(City city);
}