package com.Smartcart.Backend.service;

import com.Smartcart.Backend.model.Cart;
import com.Smartcart.Backend.repository.CartRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    CartRepository repo;

    public Cart addToCart(
            Cart cart){

        return repo.save(cart);

    }

    public List<Cart>
    getCartItems(){

        return repo.findAll();

    }

    public void removeItem(
            Long id){

        repo.deleteById(id);

    }

}