package ru.netology.demo.controller;

import ru.netology.demo.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/fetch-product")
    public String fetchProduct(@RequestParam String name) {
        return repository.getProductName(name);
    }
}
