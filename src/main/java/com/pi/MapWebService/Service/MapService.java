package com.pi.MapWebService.Service;

import com.pi.MapWebService.Exceptions.ItemNotFoundException;
import com.pi.MapWebService.Model.City;
import com.pi.MapWebService.Model.Shop;
import com.pi.MapWebService.Repository.CityRepository;
import com.pi.MapWebService.Repository.ShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MapService {

    private final ShopRepository shopRepository;
    private final CityRepository cityRepository;

    public MapService(CityRepository cityRepository, ShopRepository shopRepository) {
        this.cityRepository = cityRepository;
        this.shopRepository = shopRepository;
    }

    //return list of all cities
    public List<City> getAllCities() { return cityRepository.findAll();}

    //return list of shops located in a given city or throws exception if city not found
    public List<Shop> getShopsByCity(String cityName) {
        City city = cityRepository.findByCityName(cityName)
                .orElseThrow(() -> new ItemNotFoundException("City: [" + cityName + "] not found"));

        return shopRepository.findByCity(city);
    }

    public Optional<Shop> getShopByID(String shopID) {
        Shop shop = shopRepository.findById(shopID)
                .orElseThrow(() -> new ItemNotFoundException("Shop: [" + shopID + "] not found"));

        return shopRepository.findById(shopID);
    }
}
