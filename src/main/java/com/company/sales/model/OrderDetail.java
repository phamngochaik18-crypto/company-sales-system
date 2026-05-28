/*
 * Author: Phạm Ngọc Hải
 * Date: 2026-05-28
 * Purpose: OrderDetail entity (junction table for Order and Product)
 */
package com.company.sales.model;

import java.util.Objects;

public class OrderDetail {
    private int orderDetailId;
    private int orderId;
    private int productId;
    private int quantityOrdered;
    private double priceEach;
    private double lineTotal;

    // Constructor
    public OrderDetail(int orderDetailId, int orderId, int productId,
                      int quantityOrdered, double priceEach) {
        this.orderDetailId = orderDetailId;
        this.orderId = orderId;
        this.productId = productId;
        this.quantityOrdered = quantityOrdered;
        this.priceEach = priceEach;
        this.lineTotal = quantityOrdered * priceEach;
    }

    // Getters and Setters
    public int getOrderDetailId() { return orderDetailId; }
    public void setOrderDetailId(int orderDetailId) { this.orderDetailId = orderDetailId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getQuantityOrdered() { return quantityOrdered; }
    public void setQuantityOrdered(int quantityOrdered) {
        this.quantityOrdered = quantityOrdered;
        this.lineTotal = quantityOrdered * priceEach;
    }

    public double getPriceEach() { return priceEach; }
    public void setPriceEach(double priceEach) {
        this.priceEach = priceEach;
        this.lineTotal = quantityOrdered * priceEach;
    }

    public double getLineTotal() { return lineTotal; }
    public void setLineTotal(double lineTotal) { this.lineTotal = lineTotal; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderDetail that = (OrderDetail) o;
        return orderDetailId == that.orderDetailId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderDetailId);
    }

    @Override
    public String toString() {
        return "OrderDetail{" +
                "orderDetailId=" + orderDetailId +
                ", orderId=" + orderId +
                ", productId=" + productId +
                ", quantityOrdered=" + quantityOrdered +
                ", priceEach=" + priceEach +
                ", lineTotal=" + lineTotal +
                '}';
    }
}
