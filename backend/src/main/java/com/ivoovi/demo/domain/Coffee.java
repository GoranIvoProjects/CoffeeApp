package com.ivoovi.demo.domain;


import com.ivoovi.demo.dto.CoffeeRequestDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "coffee")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Coffee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name" , nullable = false)
    private String name;

    @Column(name = "rating" , nullable = false)
    private int rating;

    @Column(name = "description" , nullable = false)
    private String description;

    @Column(name = "drink" , nullable = false)
    private Boolean drink;

    public Coffee(CoffeeRequestDto coffeeRequestDto) {
        this.name = coffeeRequestDto.getName();
        this.rating = coffeeRequestDto.getRating();
        this.description = coffeeRequestDto.getDescription();
        this.drink= coffeeRequestDto.getDrink();
    }
}
