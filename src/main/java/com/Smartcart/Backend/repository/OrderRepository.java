package com.Smartcart.Backend.repository;

import com.Smartcart.Backend.model.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository
        extends JpaRepository<Order,Long>{

}