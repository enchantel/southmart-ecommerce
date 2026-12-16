package com.example.southmartbackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "product_type")
public class ProductType {
    // Fields
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "typeid")
    private Integer typeID;

    @Column(name = "product_type_name", nullable = false)
    private String productTypeName;

    public ProductType() {
    }

    public ProductType(int i, String sampleType) {
        this.typeID = i;
        this.productTypeName = sampleType;
    }

    // Getters and Setters
    public Integer getTypeID() { return typeID; }
    public void setTypeID(Integer typeID) { this.typeID = typeID; }
    public String getProductTypeName() { return productTypeName; }
    public void setProductTypeName(String productTypeName) { this.productTypeName = productTypeName; }
}
