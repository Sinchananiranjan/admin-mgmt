package com.project.admin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing a Customer within the platform.
 *
 * This entity maps directly to the customers table in the database.
 * It stores essential information such as personal details, account status,
 * and the timestamp when the customer account was created.
 *
 * Typical usage includes:
 * - Displaying customer list and detailed information in the admin panel
 * - Activating or deactivating customer accounts by administrators
 * - Providing data for dashboard analytics and customer management features
 *
 * Sensitive information such as passwords is intentionally excluded,
 * as authentication and credential management are handled by a separate service.
 */
@Entity
@Table(name = "customers")
public class Customer {

    /** Auto-generated unique ID of the customer */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    /** Full name of the customer */
    @Column(name = "full_name")
    private String fullName;

    /** Email address registered by the customer */
    @Column(name = "email")
    private String email;

    /** Phone number of the customer */
    @Column(name = "phone")
    private String phone;

    /** Address provided by the customer */
    @Column(name = "address")
    private String address;

    /** Account status: TRUE = Active, FALSE = Inactive */
    @Column(name = "status")
    private Boolean status;

    /** Timestamp when the customer account was created */
    @Column(name = "created_at")
    private LocalDateTime createdAt;


    // Getters and Setters

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}