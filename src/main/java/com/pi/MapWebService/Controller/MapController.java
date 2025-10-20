package com.pi.MapWebService.Controller;

import com.pi.MapWebService.Model.City;
import com.pi.MapWebService.Model.Shop;
import com.pi.MapWebService.Service.MapService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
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
    @Path("/shops/{cityId}")
    public List<Shop> getShopsByCity(@PathParam("cityId") String cityID) {
        return mapService.getShopsByCity(cityID);
    }

}
