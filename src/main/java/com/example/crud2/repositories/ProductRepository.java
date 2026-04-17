package com.example.crud2.repositories;

import com.example.crud2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
