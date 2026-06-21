package org.example.demo_springproject.repository;

import org.example.demo_springproject.entites.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContains(String Kw);
}
