package com.project.admin.service.impl;

import com.project.admin.dto.AdminSummaryReportDTO;
import com.project.admin.dto.MonthlyGrowthDTO;
import com.project.admin.dto.MonthlyRevenueDTO;
import com.project.admin.dto.VendorReportDTO;
import com.project.admin.entity.Vendor;
import com.project.admin.repository.OrderRepository;
import com.project.admin.repository.ProductRepository;
import com.project.admin.repository.ReportRepository;
import com.project.admin.repository.VendorRepository;
import com.project.admin.service.ReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of {@link ReportService} providing analytics and reporting
 * data for the Admin Dashboard and Vendor Insights screens.
 */
@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ReportRepository reportRepository;

    /**
     * Builds dashboard summary metrics for orders, revenue, and averages.
     */
    @Override
    public AdminSummaryReportDTO getAdminSummary() {

        AdminSummaryReportDTO dto = new AdminSummaryReportDTO();

        Long totalOrders = orderRepository.countTotalOrders();
        Double totalRevenue = orderRepository.sumTotalRevenue();

        dto.setTotalOrders(totalOrders);
        dto.setTotalRevenue(totalRevenue);
        dto.setAverageOrderValue(totalOrders != 0 ? totalRevenue / totalOrders : 0.0);

        return dto;
    }

    /**
     * Builds vendor performance analytics across:
     * products, revenue, and orders.
     */
    @Override
    public List<VendorReportDTO> getVendorReports() {

        List<Vendor> vendors = vendorRepository.findAll();
        List<VendorReportDTO> reports = new ArrayList<>();

        for (Vendor vendor : vendors) {
            VendorReportDTO dto = new VendorReportDTO();

            dto.setVendorId(vendor.getVendorId());
            dto.setVendorName(vendor.getVendorName());

            Long totalProducts = productRepository.countProductsByVendorId(vendor.getVendorId());
            Long totalOrders = orderRepository.countOrdersByVendorId(vendor.getVendorId());
            Double totalRevenue = orderRepository.sumRevenueByVendorId(vendor.getVendorId());

            dto.setTotalProducts(totalProducts != null ? totalProducts : 0);
            dto.setTotalOrders(totalOrders != null ? totalOrders : 0);
            dto.setTotalRevenue(totalRevenue != null ? totalRevenue : 0.0);
            dto.setAverageOrderValue(
                (totalOrders != null && totalOrders > 0)
                    ? totalRevenue / totalOrders
                    : 0.0
            );

            reports.add(dto);
        }
        return reports;
    }

    /**
     * Returns month-wise customer and vendor growth
     * used in the Platform Growth chart.
     */
    @Override
    public List<MonthlyGrowthDTO> getMonthlyGrowth() {
        return reportRepository.getMonthlyGrowth();
    }

    /**
     * Returns month-wise revenue trend used in the dashboard Line Chart.
     */
    @Override
    public List<MonthlyRevenueDTO> getMonthlyRevenue() {
        return reportRepository.getMonthlyRevenue();
    }
}