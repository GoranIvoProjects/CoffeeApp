package com.ivoovi.demo.dto;

import com.ivoovi.demo.domain.Coffee;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CoffeeResponseDto {
    private int id;
    private String name;
    private int rating;
    private String description;
    private Boolean drink;


}
