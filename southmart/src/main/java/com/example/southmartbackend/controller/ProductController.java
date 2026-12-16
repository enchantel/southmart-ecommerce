package com.example.southmartbackend.controller;

import com.example.southmartbackend.dto.ProductResponse;
import com.example.southmartbackend.model.Product;
import com.example.southmartbackend.service.ProductService;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import com.example.southmartbackend.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productService.getAllProducts(pageable);
    }

    //filter by product type
    @GetMapping("/filter")
    public Page<ProductResponse> filterProductsByType(@RequestParam Integer typeId, Pageable pageable) {
        return productService.getProductTypeById(typeId, pageable);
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
