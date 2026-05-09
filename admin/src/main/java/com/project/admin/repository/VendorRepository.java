package com.project.admin.repository;

import com.project.admin.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository interface for managing {@link Vendor} entities.
 *
 * Used throughout the Admin Panel for: 
 *  
 *     Fetching all vendors 
 *     Fetching pending vendors 
 *     Counting approved vendors for dashboard analytics 
 *     Vendor approval & onboarding workflow 
 * */
public interface VendorRepository extends JpaRepository<Vendor, Long> {

    /**
     * Counts all vendors whose status is marked as APPROVED.
     *
     * @return total number of approved vendors
     */
    @Query("SELECT COUNT(v) FROM Vendor v WHERE v.status = 'APPROVED'")
    Long countApprovedVendors();

    /**
     * Finds all vendors filtered by their approval status.
     *
     * @param status vendor status (PENDING, APPROVED, REJECTED)
     * @return list of vendors matching the status
     */
    List<Vendor> findByStatus(String status);
}