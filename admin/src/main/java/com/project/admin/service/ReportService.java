package com.project.admin.service;

import java.util.List;

import com.project.admin.dto.AdminSummaryReportDTO;
import com.project.admin.dto.MonthlyGrowthDTO;
import com.project.admin.dto.MonthlyRevenueDTO;
import com.project.admin.dto.VendorReportDTO;

/**
 * Service interface exposing analytics and reporting features for the Admin Panel.
 *
 * This includes:
 *
 *    Summary metrics for dashboard cards
 *    Vendor performance reports
 *    Monthly customer/vendor growth
 *    Monthly revenue trends
 * 
 *
 * These values power the dashboard charts and analytics sections.
 */
public interface ReportService {

    /**
     * Retrieves platform summary statistics for the dashboard.
     *
     * @return {@link AdminSummaryReportDTO}
     */
    AdminSummaryReportDTO getAdminSummary();

    /**
     * Retrieves performance statistics for each vendor.
     *
     * @return list of {@link VendorReportDTO}
     */
    List<VendorReportDTO> getVendorReports();

    /**
     * Retrieves month‑wise customer and vendor growth.
     *
     * @return list of {@link MonthlyGrowthDTO}
     */
    List<MonthlyGrowthDTO> getMonthlyGrowth();

    /**
     * Retrieves month‑wise platform revenue trend.
     *
     * @return list of {@link MonthlyRevenueDTO}
     */
    List<MonthlyRevenueDTO> getMonthlyRevenue();
}