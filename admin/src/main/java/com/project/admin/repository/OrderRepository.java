package com.project.admin.repository;

import com.project.admin.entity.Order;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

/**
 * Repository interface for interacting with the {@link Order} entity.
 *
 * This repository provides custom query methods used throughout the
 * Admin Dashboard, Vendor Analytics, and Customer Insights modules.
 *
 * It extends JpaRepository<Order, Long> which provides:
 * - Standard CRUD operations
 * - Pagination and sorting features
 * - Query method generation based on method names
 *
 * This interface also includes several analytical queries such as:
 * - Counting total orders
 * - Summing total revenue
 * - Fetching vendor-specific metrics
 * - Fetching customer-specific metrics
 */
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Returns the total revenue generated from all orders.
     * 
     * @return total revenue (0 if no orders exist)
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o")
    Double totalRevenue();


    /**
     * Counts the number of orders placed by a specific customer.
     *
     * @param customerId ID of the customer
     * @return number of orders belonging to the customer
     */
    @Query("""
           SELECT COUNT(o)
           FROM Order o
           WHERE o.customerId = :customerId
    """)
    Long countOrdersByCustomerId(@Param("customerId") Long customerId);


    /**
     * Calculates the total amount spent by a specific customer.
     *
     * @param customerId ID of the customer
     * @return sum of totalAmount for all orders by the customer
     */
    @Query("""
           SELECT COALESCE(SUM(o.totalAmount), 0)
           FROM Order o
           WHERE o.customerId = :customerId
    """)
    Double sumOrdersByCustomerId(@Param("customerId") Long customerId);


    /**
     * Counts the number of orders received by a specific vendor.
     *
     * @param vendorId ID of the vendor
     * @return number of orders belonging to that vendor
     */
    @Query("SELECT COUNT(o) FROM Order o WHERE o.vendorId = :vendorId")
    Long countOrdersByVendorId(@Param("vendorId") Long vendorId);


    /**
     * Calculates the total revenue earned by a vendor.
     *
     * @param vendorId ID of the vendor
     * @return sum of totalAmount for all vendor orders
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.vendorId = :vendorId")
    Double sumRevenueByVendorId(@Param("vendorId") Long vendorId);


    /**
     * Returns the total number of orders across the entire platform.
     *
     * @return count of all orders
     */
    @Query("SELECT COUNT(o) FROM Order o")
    Long countTotalOrders();


    /**
     * Returns the total revenue generated from all platform orders.
     *
     * @return sum of totalAmount across all orders
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o")
    Double sumTotalRevenue();
}