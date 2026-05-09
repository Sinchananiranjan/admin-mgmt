package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) used to represent the summary metrics
 * shown on the Admin Dashboard.
 *
 * This DTO typically includes:
 * 
 *     Total number of orders placed on the platform
 *     Total revenue generated from all orders
 *     Average order value (Total Revenue / Total Orders)
 * 
 *
 * The values are computed in the backend (ReportService) and sent
 * to the frontend dashboard for visualization inside summary cards.
 */
public class AdminSummaryReportDTO {

    /** Total number of orders placed on the platform */
    private Long totalOrders;

    /** Total revenue generated from all orders */
    private Double totalRevenue;

    /** Average order value (totalRevenue / totalOrders) */
    private Double averageOrderValue;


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