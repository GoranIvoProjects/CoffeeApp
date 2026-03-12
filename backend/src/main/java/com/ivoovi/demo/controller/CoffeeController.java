package com.ivoovi.demo.controller;

import com.ivoovi.demo.dto.CoffeeRequestDto;
import com.ivoovi.demo.dto.CoffeeResponseDto;
import com.ivoovi.demo.service.CoffeeService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
@AllArgsConstructor

public class CoffeeController {

    private final CoffeeService coffeeService;

    @GetMapping
    public ResponseEntity<List<CoffeeResponseDto>> getAllCoffee(){
        return ResponseEntity.ok(coffeeService.getAllCoffees());
    }

    @PostMapping("/new")
    public ResponseEntity<?> saveCoffee(@Valid @RequestBody CoffeeRequestDto coffeeRequestDto){
        coffeeService.saveCoffee(coffeeRequestDto);
        return new ResponseEntity<>( HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCoffee(@PathVariable Integer id) {
        coffeeService.deleteCoffee(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCoffee(@PathVariable Integer id,
                                             @RequestBody CoffeeRequestDto dto) {
        coffeeService.updateCoffee(id, dto);
        return ResponseEntity.ok().build();
    }
}
