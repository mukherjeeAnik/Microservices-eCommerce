package com.anik.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.models.CartItem;

public interface CartItemDao extends JpaRepository<CartItem, Integer>{

}
