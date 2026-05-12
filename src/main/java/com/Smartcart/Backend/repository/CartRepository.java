package com.Smartcart.Backend.repository;

import com.Smartcart.Backend.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}