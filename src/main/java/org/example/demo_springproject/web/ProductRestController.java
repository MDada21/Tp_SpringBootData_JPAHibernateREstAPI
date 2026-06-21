package org.example.demo_springproject.web;

import org.example.demo_springproject.entites.Product;
import org.example.demo_springproject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductRestController {

    @Autowired
    private ProductRepository productRepository;
    @GetMapping("/Products")
    public List<Product> allProducts(){
        return productRepository.findAll();
    }

    @GetMapping("/Products/{id}")
    public Product findById(@PathVariable Long id) {
        return productRepository.findById(id).orElseThrow(
                () -> new RuntimeException("product not found")
        );
    }

    @GetMapping("/find/Products")
    public List<Product> findProducts(String kw){
        return productRepository.findByNameContains(kw);

    }

    @PostMapping("Products/save")
    public Product AddProduct(@RequestBody Product p){
        return productRepository.save(p);

    }

    @DeleteMapping
    public void Delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }

}
