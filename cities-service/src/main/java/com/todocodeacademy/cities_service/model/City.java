package com.todocodeacademy.cities_service.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class City {

    private Long idCiudad;
    private String name;
    private String continent;
    private String country;
    private String state;

}
