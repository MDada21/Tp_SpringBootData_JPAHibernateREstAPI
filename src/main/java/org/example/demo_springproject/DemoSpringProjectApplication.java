package org.example.demo_springproject;

import org.example.demo_springproject.entites.Product;
import org.example.demo_springproject.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoSpringProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringProjectApplication.class, args);
    }


    @Bean
    CommandLineRunner Start(ProductRepository productRepository){
        return args -> {
     Product P1 = new Product(null,4500,"pc",3);
     productRepository.save(P1);
     Product p2 = Product.builder()
             .name("printer").price(400).quantity(5).build();
     productRepository.save(p2);

            List<Product> products = productRepository.findAll();
            products.forEach(product -> {
                System.out.println(product.toString());
            });
        };
    }
}
