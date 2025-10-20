package com.pi.MapWebService.Controller;

import com.pi.MapWebService.Model.City;
import com.pi.MapWebService.Model.Shop;
import com.pi.MapWebService.Service.MapService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.stereotype.Component;

import java.util.List;

@Path("/map")
@Produces(MediaType.APPLICATION_JSON)
@Component
public class MapController {

    private final MapService mapService;

    public MapController(MapService mapService) {
       this.mapService = mapService;
    }

    @GET
    @Path("/cities")
    public List<City> getAllCities() {
        return mapService.getAllCities();
    }


    @GET
    @Path("/shops")
    public List<Shop> getShopsByCity(@QueryParam("city") String cityName) {
        return mapService.getShopsByCity(cityName);
    }

}
