package com.restyleApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.restyleApp.entity.Product;
import com.restyleApp.service.ProductService;

@Controller
public class SellController {

    @Autowired
    private ProductService productService;

    // ================= SELL PAGE =================

    @GetMapping("/sell")
    public String sellPage() {

        return "sell";
    }

    // ================= SAVE SELL PRODUCT =================

    @PostMapping("/saveSellProduct")
    public String saveSellProduct(Product product) {

        product.setType("SELL");

        productService.saveProduct(product);

        return "redirect:/buy";
    }

}