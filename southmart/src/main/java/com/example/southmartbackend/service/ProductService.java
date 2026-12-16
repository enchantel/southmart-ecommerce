package com.example.southmartbackend.service;

import com.example.southmartbackend.dto.ProductRequest;
import com.example.southmartbackend.dto.ProductResponse;
import com.example.southmartbackend.model.Product;
import com.example.southmartbackend.repository.ProductRepository;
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

    // TODO: Implement methods for product management (create, update, delete, etc.)
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductResponse::from)
                .toList();
    }

    // get by id
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Integer id) {
        return productRepository.findById(id)
                .map(ProductResponse::from)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    //create
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setProductName(request.name());
        product.setDescription(request.description());
        product.setProductType(request.productType());
        return ProductResponse.from(productRepository.save(product));
    }

    //update
    @Transactional
    public ProductResponse updateProduct(Integer id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setProductName(updatedProduct.getProductName());
                    product.setDescription(updatedProduct.getDescription());
                    product.setProductType(updatedProduct.getProductType());
                    Product savedProduct = productRepository.save(product);
                    return ProductResponse.from(savedProduct);
                })
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    //delete
    @Transactional
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    public class ProductNotFoundException extends RuntimeException {
        public ProductNotFoundException(Integer id) {
            super("Product not found with id: " + id);
        }
    }

}
