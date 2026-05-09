package com.project.admin.repository;

import com.project.admin.entity.Product;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

/**
 * Repository for performing CRUD operations and custom queries on the
 * {@link Product} entity.
 *
 * This repository is used in the Admin Panel for:
 * - Counting active products
 * - Fetching products created by a specific vendor
 * - Fetching products filtered by status (PENDING, APPROVED, REJECTED)
 *
 * It also supports product approval operations, vendor dashboards,
 * and admin analytics modules.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Counts the total number of products that are currently active/approved.
     *
     * @return number of active products
     */
    @Query("SELECT COUNT(p) FROM Product p WHERE p.status = 'ACTIVE'")
    Long countActiveProducts();

    /**
     * Counts products associated with a specific vendor.
     *
     * @param vendorId ID of the vendor
     * @return total number of products uploaded by the vendor
     */
    @Query("SELECT COUNT(p) FROM Product p WHERE p.vendorId = :vendorId")
    Long countProductsByVendorId(@Param("vendorId") Long vendorId);

    /**
     * Retrieves all products filtered by status.
     *
     * @param status product status (PENDING / APPROVED / REJECTED)
     * @return list of matching products
     */
    List<Product> findByStatus(String status);
}