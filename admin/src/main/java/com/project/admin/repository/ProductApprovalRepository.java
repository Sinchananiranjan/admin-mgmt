package com.project.admin.repository;

import com.project.admin.entity.ProductApproval;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for managing {@link ProductApproval} records.
 *
 * Stores admin decisions made during product moderation. Each record contains:
 * - Approval or rejection status
 * - Admin remarks
 * - Timestamp of approval
 * - Product and admin relationship metadata
 *
 * This repository is used by:
 * - ProductApprovalService
 * - Admin Product Approval module
 * - Platform audit logs
 */
public interface ProductApprovalRepository extends JpaRepository<ProductApproval, Long> {
}