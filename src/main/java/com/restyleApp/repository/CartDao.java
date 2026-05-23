package com.restyleApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restyleApp.entity.Cart;

public interface CartDao
        extends JpaRepository<Cart, Long>{

    List<Cart> findByUserId(Long userId);
    
    
    void deleteById(Long id);

}