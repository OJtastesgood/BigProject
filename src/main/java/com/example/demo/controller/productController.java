package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.product;
import com.example.demo.services.productService;

@RestController
@RequestMapping("/api/products")
public class productController {
    @Autowired
    private productService productService;

    @GetMapping
    public ResponseEntity<List<product>>getAllProducts(){
        List<product> products =productService.getAllProducts();
        return ResponseEntity.ok(products);
    }
    @PostMapping
    public 
}
