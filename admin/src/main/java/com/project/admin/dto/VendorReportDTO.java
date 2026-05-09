package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) representing detailed vendor analytics
 * used in the Admin Reports and Analytics module.
 *
 * This DTO provides performance metrics for each vendor and is returned
 * by the /admin/reports/vendors API endpoint.
 *
 * Typical fields include:
 * - vendorId: Unique vendor identifier
 * - vendorName: Vendor’s registered business name
 * - totalProducts: Number of products the vendor has listed
 * - totalOrders: Number of customer orders received by the vendor
 * - totalRevenue: Total revenue generated from all orders
 * - averageOrderValue: Total revenue divided by total orders
 *
 * This DTO is used to populate:
 * - Vendor Analytics Table
 * - Vendor Performance Reports
 * - Dashboard insights
 *
 * Additional fields (such as address, contact details, etc.)
 * are intentionally excluded to keep reporting operations lightweight.
 */
public class VendorReportDTO {

    /** Unique identifier of the vendor */
    private Long vendorId;

    /** Name of the vendor */
    private String vendorName;

    /** Total number of approved/active products listed by the vendor */
    private Long totalProducts;

    /** Total number of customer orders received by the vendor */
    private Long totalOrders;

    /** Total revenue generated from all orders received by the vendor */
    private Double totalRevenue;

    /** Average order value = totalRevenue / totalOrders */
    private Double averageOrderValue;


  

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public Long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Double getAverageOrderValue() {
        return averageOrderValue;
    }

    public void setAverageOrderValue(Double averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
}