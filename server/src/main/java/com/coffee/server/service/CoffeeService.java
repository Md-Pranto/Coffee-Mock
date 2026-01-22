package com.coffee.server.service;

import com.coffee.server.model.Coffee;
import com.coffee.server.repository.CoffeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeService {

    private final CoffeeRepository coffeeRepository;

    public CoffeeService(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    public Coffee createCoffee(Coffee coffee) {
        if (coffeeRepository.findByName(coffee.getName()).isPresent()) {
             throw new IllegalArgumentException("Coffee with this name already exists");
        }
        coffee.generateId();
        return coffeeRepository.save(coffee);
    }

    public List<Coffee> getAllCoffees() {
        return coffeeRepository.findAll();
    }
}
