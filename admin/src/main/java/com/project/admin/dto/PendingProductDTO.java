package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) representing a product that is currently in
 * PENDING status and awaiting admin approval.
 *
 * This DTO is returned by the /admin/products/pending API endpoint and
 * is used to populate the list of pending products on the admin panel.
 *
 * The Admin Panel uses this DTO to display:
 * - Product name
 * - Vendor ID (who submitted it)
 * - Product status
 * - Approve/Reject actions
 *
 * Only minimal fields are included to keep the API lightweight.
 * Detailed fields such as description, price, category, or images are
 * intentionally excluded because they are handled separately in the
 * product details modal when needed.
 */
public class PendingProductDTO {

    /** Unique ID of the product awaiting approval */
    private Long productId;

    /** Vendor ID of the vendor who submitted this product */
    private Long vendorId;

    /** Name of the product */
    private String productName;

    /** Current status of the product (PENDING / APPROVED / REJECTED) */
    private String status;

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