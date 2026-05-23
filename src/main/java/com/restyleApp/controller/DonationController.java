package com.restyleApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.restyleApp.entity.Product;
import com.restyleApp.service.ProductService;

@Controller
public class DonationController {

    @Autowired
    private ProductService productService;

    // ================= DONATION PAGE =================

    @GetMapping("/donate")
    public String donatePage() {

        return "donate";
    }

    // ================= SAVE DONATION =================

    @PostMapping("/saveDonation")
    public String saveDonation(Product product) {

        product.setType("DONATE");

        // Donation product free
        product.setPrice(0);

        productService.saveProduct(product);

        return "redirect:/buy";
    }

}