package com.example.weather.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import com.example.weather.domain.Meteo;
import com.example.weather.domain.Location;

import java.time.LocalDate;

@RepositoryRestResource(path = "meteo", collectionResourceRel = "meteo")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            Location location,
            Pageable pageable
    );
}
