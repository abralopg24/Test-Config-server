package com.todocodeacademy.hotels_service.controller;

import com.todocodeacademy.hotels_service.model.Hotel;
import com.todocodeacademy.hotels_service.service.IHotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/hotels")
public class HotelController {


    @Autowired
    private IHotelService servHotel;

    @GetMapping("/{city_id}")
    public List<Hotel> getHotelsByCityId (@PathVariable Long city_id) {
        return servHotel.getHotelsByCityId(city_id);

    }
}
