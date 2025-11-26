package com.example.weather.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String countryCode; // np. "PL", "DE"

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meteo> meteoReadings;

    public Location() {}

    public Location(String city, String countryCode) {
        this.city = city;
        this.countryCode = countryCode;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public List<Meteo> getMeteoReadings() {
        return meteoReadings;
    }

    public void setMeteoReadings(List<Meteo> meteoReadings) {
        this.meteoReadings = meteoReadings;
    }
}
