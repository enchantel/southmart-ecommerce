package com.example.southmartbackend.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inventoryid")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "itemid", nullable = false)
    private Item item;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name="updatedat")
    private LocalDateTime updatedAt;

    // Getters and Setters
    public Integer getInventoryID() { return id; }
    public void setInventoryID(Integer inventoryID) { this.id = inventoryID; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
