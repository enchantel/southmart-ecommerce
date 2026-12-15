package com.example.southmartbackend.model;

import jakarta.persistence.*;

@Entity
public class ProductType {
    // Fields
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "typeid")
    private Integer typeID;

    @Column(name = "product_type_name", nullable = false)
    private String productTypeName;

    // Getters and Setters
    public Integer getTypeID() {
        return typeID;
    }

    public void setTypeID(Integer typeID) {
        this.typeID = typeID;
    }

    public String getProductTypeName() {
        return productTypeName;
    }

    public void setProductTypeName(String productTypeName) {
        this.productTypeName = productTypeName;
    }
}
