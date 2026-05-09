package com.project.admin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing the approval status of a product submitted by a vendor.
 *
 * This entity maps to the product_approval table and stores the admin's
 * decision (APPROVED or REJECTED) along with metadata such as:
 * - approvalId: Unique ID for the approval record
 * - productId: The product being approved or rejected
 * - approvedBy: Admin ID who performed the approval action
 * - approvalStatus: Indicates whether the product is APPROVED or REJECTED
 * - remarks: Optional explanation provided by the admin for the decision
 * - approvedAt: Timestamp of when the approval was made
 *
 * This entity is typically used in:
 * - Product approval workflow
 * - Vendor submission review processes
 * - Admin audit logging
 * - Reporting and compliance modules
 *
 * Each product submission includes one approval entry to ensure
 * traceability and accountability in platform moderation.
 */
@Entity
@Table(name = "product_approval")
public class ProductApproval {

    /** Primary key for the approval record */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_id")
    private Long approvalId;

    /** ID of the product being approved or rejected */
    @Column(name = "product_id")
    private Long productId;

    /** ID of the admin user who approved/rejected the product */
    @Column(name = "approved_by")
    private Long approvedBy;

    /**
     * Status of the approval.
     * <p>Allowed values:</p>
     * <ul>
     *     <li>APPROVED</li>
     *     <li>REJECTED</li>
     * </ul>
     */
    @Column(name = "approval_status")
    private String approvalStatus;

    /** Optional admin remarks regarding approval or rejection */
    @Column(name = "remarks")
    private String remarks;

    /** Date and time when the product was approved or rejected */
    @Column(name = "approved_at")
    private LocalDateTime approvedAt;


    // Getters and Setters

    public Long getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(Long approvalId) {
        this.approvalId = approvalId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }
}