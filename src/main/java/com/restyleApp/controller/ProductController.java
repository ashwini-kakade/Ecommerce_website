package com.restyleApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.restyleApp.entity.Product;
import com.restyleApp.service.ProductService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    // ================= BUY PAGE =================

    @GetMapping("/buy")
    public String buyPage(Model model) {

        List<Product> products =
                productService.getAllProducts();

        model.addAttribute("products", products);

        return "buy";
    }

    // ================= ADD PRODUCT PAGE =================

    @GetMapping("/add-product")
    public String addProductPage() {

        return "add";
    }

    // ================= SAVE PRODUCT =================

    @PostMapping("/saveProduct")
    public String saveProduct(Product product) {

        productService.saveProduct(product);

        return "redirect:/buy";
    }
    
    @GetMapping("/editProduct/{id}")
    public String editProduct(@PathVariable Long id,
                              Model model) {

        Product product =
                productService.getProductById(id);

        model.addAttribute("product", product);

        return "edit-product";
    }
    
    @PostMapping("/updateProduct")
    public String updateProduct(Product product) {

        productService.saveProduct(product);

        return "redirect:/buy";
    }
    
    @GetMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/buy";
    }

}