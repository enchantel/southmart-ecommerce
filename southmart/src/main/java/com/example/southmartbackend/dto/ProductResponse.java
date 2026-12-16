package com.example.southmartbackend.dto;

import com.example.southmartbackend.model.ProductType;
import com.example.southmartbackend.model.User;

public record ProductResponse(Integer id, String name, String description, User seller, ProductType productType) {
    public static ProductResponse from(com.example.southmartbackend.model.Product product) {
        return new ProductResponse(
                product.getProductID(),
                product.getProductName(),
                product.getDescription(),
                product.getSellerID(),
                product.getProductType()
        );
    }
}
