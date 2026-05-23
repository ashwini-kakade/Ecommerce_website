package com.restyleApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.restyleApp.entity.Product;
import com.restyleApp.service.ProductService;

@Controller
public class BillingController {

    @Autowired
    private ProductService productService;

    // OPEN BILLING PAGE
    @GetMapping("/buyNow/{id}")
    public String buyNow(@PathVariable Long id,
                         Model model) {

        Product product =
                productService.getProductById(id);

        model.addAttribute("product", product);

        return "billing";
    }

    // PLACE ORDER
    @PostMapping("/placeOrder")
    public String placeOrder() {

        return "success";
    }
}