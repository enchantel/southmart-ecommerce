package com.example.southmartbackend.service;

import com.example.southmartbackend.dto.ProductRequest;
import com.example.southmartbackend.model.Product;
import com.example.southmartbackend.model.ProductType;
import com.example.southmartbackend.repository.ProductRepository;
import com.example.southmartbackend.dto.ProductResponse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    @Test
    void testGetProductById_savesandReturnsTheFoundProduct() {
        // Test logic for getProductById
        Product product = new Product();
        when(productRepository.findById(1)).thenReturn(Optional.of(product));
        ProductResponse result = productService.getProductById(1);
        assertNotNull(result);
    }

    @Test
    void testCreateProduct_savesAndReturnsTheCreatedProduct() {
        ProductRequest request = new ProductRequest(
                "Sample Product",
                new ProductType(1, "Sample Type"),
                "This is a sample product description"
        );
        Product saved = new Product();
        when(productRepository.save(any(Product.class))).thenReturn(saved);

        ProductResponse result = productService.createProduct(request);

        assertNotNull(result);
        verify(productRepository).save(any(Product.class));
    }
}
