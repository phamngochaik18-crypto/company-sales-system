/*
 * Author: Phạm Ngọc Hải
 * Date: 2026-05-28
 * Purpose: Product entity
 */
package com.company.sales.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Product {
    private int productId;
    private String productName;
    private String productLine;
    private String description;
    private double buyPrice;
    private double msrp; // Manufacturer's Suggested Retail Price
    private int quantityInStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor
    public Product(int productId, String productName, String productLine,
                   String description, double buyPrice, double msrp, int quantityInStock) {
        this.productId = productId;
        this.productName = productName;
        this.productLine = productLine;
        this.description = description;
        this.buyPrice = buyPrice;
        this.msrp = msrp;
        this.quantityInStock = quantityInStock;
    }

    // Getters and Setters
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductLine() { return productLine; }
    public void setProductLine(String productLine) { this.productLine = productLine; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getBuyPrice() { return buyPrice; }
    public void setBuyPrice(double buyPrice) { this.buyPrice = buyPrice; }

    public double getMsrp() { return msrp; }
    public void setMsrp(double msrp) { this.msrp = msrp; }

    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return productId == product.productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", msrp=" + msrp +
                ", quantityInStock=" + quantityInStock +
                '}';
    }
}
