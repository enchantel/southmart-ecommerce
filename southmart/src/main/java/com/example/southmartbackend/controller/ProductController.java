package com.example.southmartbackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @GetMapping
    public String getProducts() {
        return "List of products";
    }
    @RequestMapping(
            value="/{id}",
            method= RequestMethod.GET)
    public String getProductById() {
        return "Product details";
    }

    @RequestMapping(
            value="/{id}",
            method=RequestMethod.POST)
    public String createProduct() {
        return "Product created";
    }

    @RequestMapping(
            value="/{id}",
            method=RequestMethod.PUT)
    public String updateProduct() {
        return "Product updated";
    }

    @RequestMapping(
            value="/{id}",
            method=RequestMethod.DELETE)
    public String deleteProduct() {
        return "Product deleted";
    }
}
