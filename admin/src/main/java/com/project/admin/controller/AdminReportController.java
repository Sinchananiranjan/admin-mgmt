package com.project.admin.controller;

import com.project.admin.dto.AdminSummaryReportDTO;
import com.project.admin.dto.MonthlyGrowthDTO;
import com.project.admin.dto.MonthlyRevenueDTO;
import com.project.admin.dto.VendorReportDTO;
import com.project.admin.service.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsible for serving Admin analytics and reporting data.
 *
 * Base URL: 
 * 	/admin/reports
 *
 * This controller handles:
 * 
 *     Dashboard summary metrics
 *     Vendor-wise analytics reports
 *     Monthly customer/vendor growth trends
 *     Monthly revenue trend reports
 * 
 *
 * The APIs provided here are consumed by the Admin Dashboard, Vendor Analytics Page,
 * and various chart components on the frontend.
 */
@RestController
@RequestMapping("/admin/reports")
@CrossOrigin(origins = "*")
public class AdminReportController {

    @Autowired
    private ReportService reportService;

    /**
     * Returns summary metrics displayed in the dashboard cards such as:
     * 
     *     Total orders
     *     Total revenue
     *     Average order value
     * 
     *
     * @return {@link AdminSummaryReportDTO} containing summary analytics
     */
    @GetMapping("/summary")
    public AdminSummaryReportDTO getAdminSummary() {
        return reportService.getAdminSummary();
    }

    /**
     * Provides vendor-wise performance analytics such as:
     * 
     *     Total products
     *     Total orders
     *     Total revenue per vendor
     *     Average order value
     * 
     *
     * @return List of {@link VendorReportDTO} for all vendors
     */
    @GetMapping("/vendors")
    public List<VendorReportDTO> getVendorReports() {
        return reportService.getVendorReports();
    }

    /**
     * Returns month-wise growth trends for:
     * 
     *     New customers added per month
     *     New vendors added per month
     * 
     *
     * This data is used in the Platform Growth bar chart.
     *
     * @return List of {@link MonthlyGrowthDTO} containing growth statistics
     */
    @GetMapping("/monthly-growth")
    public List<MonthlyGrowthDTO> getMonthlyGrowth() {
        return reportService.getMonthlyGrowth();
    }

    /**
     * Returns month-wise total revenue generated on the platform.
     *
     * This data is used in the Revenue Trend line chart.
     *
     * @return List of {@link MonthlyRevenueDTO} containing revenue per month
     */
    @GetMapping("/monthly-revenue")
    public List<MonthlyRevenueDTO> getMonthlyRevenue() {
        return reportService.getMonthlyRevenue();
    }
}