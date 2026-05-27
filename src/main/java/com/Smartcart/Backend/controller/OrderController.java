package com.Smartcart.Backend.controller;

import com.Smartcart.Backend.model.Order;
import com.Smartcart.Backend.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins="http://localhost:3000")

public class OrderController {

    @Autowired
    OrderService service;

    @PostMapping
    public Order placeOrder(
            @RequestBody Order order){

        System.out.println(
                "ORDER WORKING"
        );

        return service.placeOrder(
                order
        );

    }

    @GetMapping
    public List<Order> getOrders(){

        return service.getOrders();

    }

}