package com.pi.MapWebService.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "city")
public class City {
    @Id
    @Column(name = "city_id", nullable = false, unique = true)
    private String cityId;
    @Column(name = "city_name", nullable = false)
    private String cityName;
    @Column(name = "latitude", nullable = false)
    private Double latitude;
    @Column(name = "longitude", nullable = false)
    private Double longitude;
}
