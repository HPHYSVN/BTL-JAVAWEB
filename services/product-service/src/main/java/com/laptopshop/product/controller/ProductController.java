package com.laptopshop.product.controller;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<Map<String, String>> listProducts() {
        return List.of(Map.of("name", "Laptop Gaming A", "price", "25000000", "description", "RTX 4060"));
    }
}
