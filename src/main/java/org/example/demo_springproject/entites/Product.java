package org.example.demo_springproject.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "PRODUCTS")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Product {

    @Id @GeneratedValue
    private Long id;
    private double price;
    private String name;
    private double quantity;
}
