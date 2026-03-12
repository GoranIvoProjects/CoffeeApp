package com.ivoovi.demo.service;

import com.ivoovi.demo.domain.Coffee;
import com.ivoovi.demo.dto.CoffeeRequestDto;
import com.ivoovi.demo.dto.CoffeeResponseDto;
import com.ivoovi.demo.repository.CoffeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CoffeeServiceImp implements CoffeeService {

    private CoffeeRepository coffeeRepository;

    @Override
    public void saveCoffee(CoffeeRequestDto dto) {
        Coffee coffee = new Coffee();
        coffee.setName(dto.getName());
        coffee.setRating(dto.getRating());
        coffee.setDescription(dto.getDescription());
        coffee.setDrink(dto.getDrink());

        coffeeRepository.save(coffee);

    }

    @Override
    public List<CoffeeResponseDto> getAllCoffees() {
            return coffeeRepository
                    .findAll()
                    .stream()
                    .map(this::mapToDto)
                    .toList();
    }

    @Override
    public void deleteCoffee(Integer id) {
        coffeeRepository.deleteById(id);

    }

    @Override
    public void updateCoffee(Integer id, CoffeeRequestDto dto) {
        Coffee coffee = coffeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("coffee not found"));
        coffee.setName(dto.getName());
        coffee.setRating(dto.getRating());
        coffee.setDescription(dto.getDescription());
        coffee.setDrink(dto.getDrink());

        coffeeRepository.save(coffee);
    }

    private CoffeeResponseDto mapToDto(Coffee coffee) {
        return new CoffeeResponseDto(
                coffee.getId(),
                coffee.getName(),
                coffee.getRating(),
                coffee.getDescription(),
                coffee.getDrink()
        );
    }
}
