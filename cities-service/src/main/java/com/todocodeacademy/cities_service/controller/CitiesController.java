package com.todocodeacademy.cities_service.controller;

import com.todocodeacademy.cities_service.dto.CityDTO;
import com.todocodeacademy.cities_service.service.ICityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/cities")
public class CitiesController {
    @Autowired
    private ICityService servCity;

    @GetMapping()

    public CityDTO getCityAndHotels(@RequestParam String name,
                                           @RequestParam String country){

        return servCity.getCitiesHotels(name,country);
    }
}
