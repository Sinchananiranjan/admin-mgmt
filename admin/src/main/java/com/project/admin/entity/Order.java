package com.project.admin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing an Order placed on the platform.
 *
 * This entity maps directly to the orders table in the database.
 * Each order captures key transactional details such as:
 * - orderId: Auto-generated unique identifier for the order
 * - totalAmount: Total monetary value of the order
 * - customerId: ID of the customer who placed the order
 * - vendorId: ID of the vendor fulfilling the order
 * - orderDate: Timestamp indicating when the order was created
 *
 * This entity is primarily used for:
 * - Admin revenue analytics
 * - Vendor performance reports
 * - Dashboard charts (monthly revenue trends)
 * - Order history, customer insights, and vendor insights
 */
@Entity
@Table(name = "orders")
public class Order {

    /** Unique identifier for the order (auto-incremented) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    /** Total monetary amount of the order */
    @Column(name = "total_amount")
    private Double totalAmount;

    /** ID of the customer who placed the order */
    @Column(name = "customer_id")
    private Long customerId;

    /** ID of the vendor fulfilling the order */
    @Column(name = "vendor_id")
    private Long vendorId;

    /** Timestamp when the order was placed */
    @Column(name = "order_date")
    private LocalDateTime orderDate;


    // Getters and Setters

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }
}