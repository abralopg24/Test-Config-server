package com.todocodeacademy.cities_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CityDTO {
    private Long idCiudad;
    private String name;
    private String continent;
    private String country;
    private String state;
    private List<HotelDTO> hotelLists;

}
