package com.project.admin.repository;

import com.project.admin.dto.MonthlyGrowthDTO;
import com.project.admin.dto.MonthlyRevenueDTO;
import com.project.admin.entity.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository containing analytical queries used by the Admin Dashboard.
 *
 * This repository powers:
 * 
 *      Platform Growth (Bar Chart)
 *      Revenue Trend (Line Chart)
 *      Dashboard Insights 
 *  
 *
 *  Queries aggregate month-wise customer/vendor growth and revenue data. 
 */
public interface ReportRepository extends JpaRepository<Order, Long> {

    /**
     * Returns month-wise customer and vendor growth statistics.
     *
     * This is used to populate the Platform Growth chart showing:
     * 
     *    Total customers joined each month
     *    Total vendors joined each month
     * 
     *
     * @return list of {@link MonthlyGrowthDTO} containing monthly growth metrics
     */
    @Query("""
        SELECT new com.project.admin.dto.MonthlyGrowthDTO(
            TO_CHAR(c.createdAt, 'Mon'),
            COUNT(c),
            COUNT(v)
        )
        FROM Customer c
        LEFT JOIN Vendor v
            ON TO_CHAR(v.createdAt, 'Mon') = TO_CHAR(c.createdAt, 'Mon')
        WHERE c.createdAt IS NOT NULL 
        AND v.createdAt IS NOT NULL
        GROUP BY TO_CHAR(c.createdAt, 'Mon')
        ORDER BY MIN(c.createdAt)
    """)
    List<MonthlyGrowthDTO> getMonthlyGrowth();

    /**
     * Returns month-wise total revenue for the entire platform.
     *
     * Used to generate the Revenue Trend line graph on the dashboard. 
     *
     * @return list of {@link MonthlyRevenueDTO} containing revenue per month
     */
    @Query("""
        SELECT new com.project.admin.dto.MonthlyRevenueDTO(
            TO_CHAR(o.orderDate, 'Mon'),
            COALESCE(SUM(o.totalAmount), 0)
        )
        FROM Order o
        WHERE o.orderDate IS NOT NULL
        GROUP BY TO_CHAR(o.orderDate, 'Mon')
        ORDER BY MIN(o.orderDate)
    """)
    List<MonthlyRevenueDTO> getMonthlyRevenue();
}