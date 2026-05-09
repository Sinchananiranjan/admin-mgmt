package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) representing summary information
 * about a customer for the Admin Panel.
 *
 * This DTO is used in customer list views where only essential
 * summary details are needed, such as:
 *
 * - Customer ID
 * - Full Name
 * - Email address
 * - Active/Inactive status
 * - Phone number
 * - Address
 * - Total number of orders placed
 * - Total amount spent on the platform
 *
 * Additional detailed fields (such as createdAt, internal flags,
 * or passwords) are intentionally omitted to improve performance
 * and maintain security when listing customers.
 */
public class CustomerListDTO {

    /** Unique identifier of the customer */
    private Long customerId;

    /** Full name of the customer */
    private String fullName;

    /** Registered email address of the customer */
    private String email;

    /** Account status (true = active, false = inactive) */
    private Boolean status;

    /** Customer's phone number */
    private String phone;

    /** Customer's address */
    private String address;

    /** Total number of orders placed by the customer */
    private Long totalOrders;

    /** Total value of all purchases made by the customer */
    private Double totalSpent;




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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(Double totalSpent) {
        this.totalSpent = totalSpent;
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
}