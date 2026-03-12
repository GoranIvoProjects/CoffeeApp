package com.ivoovi.demo.service;

import com.ivoovi.demo.dto.CoffeeRequestDto;
import com.ivoovi.demo.dto.CoffeeResponseDto;

import java.util.List;

public interface CoffeeService {

    void saveCoffee(CoffeeRequestDto dto);
    List <CoffeeResponseDto > getAllCoffees();
    void deleteCoffee(Integer id);
    void updateCoffee(Integer id, CoffeeRequestDto dto);
}
