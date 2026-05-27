package com.Smartcart.Backend.controller;

import com.Smartcart.Backend.model.Cart;
import com.Smartcart.Backend.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins="http://localhost:3000")

public class CartController {

    @Autowired
    CartService service;

    @PostMapping
    public Cart addToCart(
            @RequestBody Cart cart){

        return service.addToCart(cart);

    }

    @GetMapping
    public List<Cart> getCartItems(){

        return service.getCartItems();

    }

    @DeleteMapping("/{id}")
    public void removeItem(
            @PathVariable Long id){

        service.removeItem(id);

    }

}