package com.project.admin.dto;

/**
 * Data Transfer Object (DTO) representing monthly customer and vendor
 * growth statistics for the Admin Dashboard analytics.
 *
 * This DTO is returned by the monthly-growth API endpoint and is used
 * to populate the "Platform Growth" bar chart on the admin dashboard.
 *
 * Each record contains:
 * - month: The month name (e.g., "Jan", "Feb") generated using PostgreSQL TO_CHAR().
 * - customers: Total number of customers who registered during that month.
 * - vendors: Total number of vendors who registered during the same month.
 *
 * The values are computed using aggregated database queries in
 * ReportRepository and consumed by the Chart.js bar graph on the frontend.
 */
public class MonthlyGrowthDTO {

    /** Month label generated from database (e.g., "Jan", "Feb") */
    private String month;

    /** Number of customers registered in the given month */
    private Long customers;

    /** Number of vendors registered in the given month */
    private Long vendors;

    /**
     * Constructs a new MonthlyGrowthDTO with the given statistics.
     *
     * @param month     The month label.
     * @param customers Total customers registered in the month.
     * @param vendors   Total vendors registered in the month.
     */
    public MonthlyGrowthDTO(String month, Long customers, Long vendors) {
        this.month = month;
        this.customers = customers;
        this.vendors = vendors;
    }

    public String getMonth() { return month; }
    public Long getCustomers() { return customers; }
    public Long getVendors() { return vendors; }
}