package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) representing monthly revenue statistics
 * used in the Admin Dashboard analytics.
 *
 * This DTO is returned by the /admin/reports/monthly-revenue
 * API endpoint and is used to populate the monthly revenue trend
 * line chart in the dashboard.
 *
 * Each object contains:
 * - month: Short month label (e.g., "Jan", "Feb"), generated using PostgreSQL TO_CHAR().
 * - revenue: Total revenue generated from orders placed in that month.
 *
 * The values are produced through aggregated SQL queries in
 * ReportRepository and are consumed directly by Chart.js
 * to generate the analytics visualization.
 */
public class MonthlyRevenueDTO {

    /** Short month label (e.g., "Jan", "Feb") */
    private String month;

    /** Total revenue generated for the given month */
    private Double revenue;

    /**
     * Constructs a new MonthlyRevenueDTO with the given values.
     *
     * @param month   The month label.
     * @param revenue The total revenue for that month.
     */
    public MonthlyRevenueDTO(String month, Double revenue) {
        this.month = month;
        this.revenue = revenue;
    }

    public String getMonth() { 
        return month; 
    }

    public Double getRevenue() { 
        return revenue; 
    }
}