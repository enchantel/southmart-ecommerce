package com.example.southmartbackend.service;

import com.example.southmartbackend.dto.ProductRequest;
import com.example.southmartbackend.dto.ProductResponse;
import com.example.southmartbackend.model.Product;
import com.example.southmartbackend.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //PRODUCTS

    @Transactional(readOnly = true)
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(ProductResponse::from);
    }

    // get by id
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Integer productId, Pageable pageable) {
        return productRepository.findById(productId)
                .map(ProductResponse::from)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    //create
    @Transactional
    public ProductResponse createProduct(ProductRequest request, Pageable pageable) {
        Product product = new Product();
        product.setProductName(request.name());
        product.setDescription(request.description());
        product.setProductType(request.productType());
        return ProductResponse.from(productRepository.save(product));
    }

    //update
    @Transactional
    public ProductResponse updateProduct(Integer productId, Product updatedProduct, Pageable pageable) {
        return productRepository.findById(productId)
                .map(product -> {
                    product.setProductName(updatedProduct.getProductName());
                    product.setDescription(updatedProduct.getDescription());
                    product.setProductType(updatedProduct.getProductType());
                    Product savedProduct = productRepository.save(product);
                    return ProductResponse.from(savedProduct);
                })
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    //delete
    @Transactional
    public void deleteProduct(Integer productId) {
        productRepository.deleteById(productId);
    }

    // PRODUCT TYPES
    @Transactional(readOnly = true)
    public Page<ProductResponse> getProductTypeById(Integer typeId, Pageable pageable) {
        return productRepository.findByProductType_typeID(typeId, pageable)
                .map(ProductResponse::from);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    public class ProductNotFoundException extends RuntimeException {
        public ProductNotFoundException(Integer id) {
            super("Product not found with id: " + id);
        }
    }

}
