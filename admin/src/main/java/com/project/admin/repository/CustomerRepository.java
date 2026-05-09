package com.project.admin.repository;

import com.project.admin.entity.Customer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for performing CRUD and custom database operations
 * on the {@link Customer} entity.
 *
 * This repository interacts with the customers table and provides
 * additional custom queries used by the admin-side Customer Management module.
 *
 * Extends {@code JpaRepository<Customer, Long>} to inherit:
 * 
 *     Standard CRUD operations
 *     Pagination and sorting support
 *     Query derivation by method names
 * 
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Retrieves the total number of customers registered on the platform.
     *
     * @return count of all customer records.
     */
    @Query("SELECT COUNT(c) FROM Customer c")
    Long countCustomers();

    /**
     * Retrieves all customers sorted by their account creation time
     * in descending order (latest registered customers first).
     *
     * This method is used to display customer lists in the Admin Panel.
     *
     * @return list of all customers ordered by createdAt descending.
     */
    @Query("SELECT c FROM Customer c ORDER BY c.createdAt DESC")
    List<Customer> findAllCustomers();
}