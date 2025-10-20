package com.pi.MapWebService.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "shop")
public class Shop {
    @Id
    @Column(name = "shop_id", nullable = false, unique = true)
    private String shopId;
    @Column(name = "shop_name", nullable = false)
    private String name;
    @Column(name = "latitude", nullable = false)
    private Double latitude;
    @Column(name = "longitude", nullable = false)
    private Double longitude;
    @Column(name = "shop_address")
    private String address;
    @Column(name = "shop_phone")
    private String phone;
    @Column(name = "email")
    private String email;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @PrePersist
    public void generateId() {
        this.shopId = "SHP-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
