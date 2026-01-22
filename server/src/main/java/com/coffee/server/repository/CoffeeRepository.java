package com.coffee.server.repository;

import com.coffee.server.model.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoffeeRepository extends JpaRepository<Coffee, String> {
    Optional<Coffee> findByName(String name);
}
