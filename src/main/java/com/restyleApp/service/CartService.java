package com.restyleApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restyleApp.entity.Cart;
import com.restyleApp.repository.CartDao;

@Service
public class CartService {

    @Autowired
    private CartDao cartDao;

    // ================= ADD TO CART =================

    public Cart addToCart(Cart cart) {

        return cartDao.save(cart);
    }

    // ================= GET USER CART =================

    public List<Cart> getUserCart(Long userId) {

        return cartDao.findByUserId(userId);
    }

    // ================= DELETE CART ITEM =================

    public void deleteCartItem(Long id) {

        cartDao.deleteById(id);
    }
    
    public void removeCartItem(Long id) {

        cartDao.deleteById(id);
    }

}