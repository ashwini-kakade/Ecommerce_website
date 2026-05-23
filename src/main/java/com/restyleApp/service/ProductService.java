package com.restyleApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restyleApp.entity.Product;
import com.restyleApp.repository.ProductDao;

@Service
public class ProductService {

    @Autowired
    private ProductDao productDao;

    // ================= SAVE PRODUCT =================

    public Product saveProduct(Product product) {

        return productDao.save(product);
    }

    // ================= GET ALL PRODUCTS =================

    public List<Product> getAllProducts() {

        return productDao.findAll();
    }

    // ================= GET PRODUCT BY ID =================

    public Product getProductById(Long id) {

        return productDao.findById(id).orElse(null);
    }

    // ================= DELETE PRODUCT =================

    public void deleteProduct(Long id) {

        productDao.deleteById(id);
    }

}