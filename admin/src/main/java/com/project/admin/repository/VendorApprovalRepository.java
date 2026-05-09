package com.project.admin.repository;

import com.project.admin.entity.VendorApproval;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository interface for managing {@link VendorApproval} records.
 *
 * This repository stores the approval decisions (APPROVED / REJECTED)
 * made by the admin during the vendor onboarding process.
 *
 * Typical use cases:
 * 
 *     Vendor approval workflow
 *     Admin audit logs
 *     Tracking vendor onboarding history
 * 
 */
public interface VendorApprovalRepository extends JpaRepository<VendorApproval, Long> {
	@Query("""
		    SELECT v 
		    FROM VendorApproval v 
		    WHERE v.vendorId = :vendorId 
		    ORDER BY v.approvedAt DESC
		""")
		List<VendorApproval> findApprovalHistory(Long vendorId);
	List<VendorApproval> findByVendorIdOrderByApprovedAtDesc(Long vendorId);
}