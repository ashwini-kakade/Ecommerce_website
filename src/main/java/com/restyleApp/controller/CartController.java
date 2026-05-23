package com.restyleApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.restyleApp.entity.Cart;
import com.restyleApp.entity.Product;
import com.restyleApp.entity.User;
import com.restyleApp.service.CartService;
import com.restyleApp.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CartService cartService;

    // ================= CART PAGE =================

    @GetMapping("/cart")
    public String cartPage(HttpSession session,
                           Model model) {

        User user =
                (User) session.getAttribute("loggedInUser");

        if(user == null) {

            return "redirect:/login";
        }

        List<Cart> cartItems =
                cartService.getUserCart(user.getId());

        model.addAttribute("cartItems",
                           cartItems);

        return "cart";
    }

    // ================= ADD TO CART =================

    @GetMapping("/addToCart/{id}")
    public String addToCart(@PathVariable Long id,
                            HttpSession session) {

        User user =
                (User) session.getAttribute("loggedInUser");

        if(user == null) {

            return "redirect:/login";
        }

        Product product =
                productService.getProductById(id);

        Cart cart = new Cart();

        cart.setUserId(user.getId());

        cart.setProductId(product.getId());

        cart.setProductName(product.getProductName());

        cart.setPrice(product.getPrice());

        cart.setImageUrl(product.getImageUrl());

        cart.setQuantity(1);

        cartService.addToCart(cart);

        return "redirect:/cart";
    }
    
    @GetMapping("/removeCart/{id}")
    public String removeCart(@PathVariable Long id) {

        cartService.removeCartItem(id);

        return "redirect:/cart";
    }
    
    @GetMapping("/checkout")
    public String checkoutPage() {

        return "checkout";
    }

}