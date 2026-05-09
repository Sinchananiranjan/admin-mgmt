package com.project.admin.entity;

import jakarta.persistence.*;

/**
 * Entity representing a Product listed by a vendor on the platform.
 *
 * This entity maps to the products table in the database.
 * It stores the essential information needed for:
 * - Admin Product Approval workflow
 * - Vendor product submissions
 * - Dashboard product metrics
 * - Reporting and analytics
 *
 * Additional product fields such as price, description, stock, or images
 * may exist in extended versions, but this core structure supports the
 * approval workflow and vendor relationship.
 */
@Entity
@Table(name = "products")
public class Product {

    /**
     * Unique identifier of the product.
     * This value is typically generated on the vendor side or via another service.
     */
    @Id
    @Column(name = "product_id")
    private Long productId;

    /** ID of the vendor who submitted this product */
    @Column(name = "vendor_id")
    private Long vendorId;

    /** Display name or title of the product */
    @Column(name = "product_name")
    private String productName;

    /**
     * Current status of the product.
     * <p>Allowed values may include:</p>
     * <ul>
     *     <li>PENDING – product waiting for admin approval</li>
     *     <li>APPROVED – product approved and visible on the platform</li>
     *     <li>REJECTED – product rejected by the admin</li>
     * </ul>
     */
    @Column(name = "status")
    private String status;


    // Getters and Setters

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}