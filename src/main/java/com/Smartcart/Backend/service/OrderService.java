package com.Smartcart.Backend.service;

import com.Smartcart.Backend.model.Order;
import com.Smartcart.Backend.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;

    public Order placeOrder(
            Order order){

        return repo.save(order);

    }

    public List<Order>
    getOrders(){

        return repo.findAll();

    }

}