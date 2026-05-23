package com.restyleApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restyleApp.entity.Product;

public interface ProductDao
        extends JpaRepository<Product, Long>{

}