package com.Smartcart.Backend.controller;

import com.Smartcart.Backend.model.Product;
import com.Smartcart.Backend.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins="http://localhost:3000")

public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping
    public List<Product> getAllProducts(){

        return service.getAllProducts();

    }

    @PostMapping
    public Product saveProduct(

            @RequestBody Product product
    ){

        return service.saveProduct(
                product
        );

    }

}