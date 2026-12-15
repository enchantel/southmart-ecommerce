package com.example.southmartbackend.model;

import jakarta.persistence.*;

@Entity
@Table (name = "product")
public class Product {
    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productid")
    private Integer productID;

    @ManyToOne
    @JoinColumn(name = "typeid", nullable = false)
    private ProductType productType;

    @ManyToOne
    @JoinColumn(name = "sellerid")
    private User seller;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "description")
    private String description;

    // Getters and Setters
    public Integer getProductID() {
        return productID;
    }

    public void setProductID(Integer productID) {
        this.productID = productID;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductType(ProductType productType) {
        this.productType = productType;
    }

    public User getSellerID() {
        return seller;
    }

    public void setSellerID(User seller) {
        this.seller = seller;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
