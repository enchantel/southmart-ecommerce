package com.example.southmartbackend.repository;

import com.example.southmartbackend.model.Product;
import com.example.southmartbackend.model.ProductType;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    Page<Product> findByProductType_typeID(Integer typeId, Pageable pageable);
}
