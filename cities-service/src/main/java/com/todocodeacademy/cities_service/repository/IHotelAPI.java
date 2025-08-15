package com.todocodeacademy.cities_service.repository;

import com.todocodeacademy.cities_service.dto.HotelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//mismo nombre de la APP en eureka server
//asi ya no es necesario configurar la URL
@FeignClient (name="hotels-service")
public interface IHotelAPI {

    @GetMapping("hotels/{id_ciudad}")
    public List<HotelDTO> getHotelsByCityId (@PathVariable("id_ciudad") Long id_ciudad);

}
