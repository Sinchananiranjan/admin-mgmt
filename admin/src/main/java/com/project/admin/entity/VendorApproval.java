package com.project.admin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing the approval record for a vendor's account.
 *
 * This entity maps to the vendor_approval table and stores
 * administrative decisions made during the vendor onboarding workflow.
 *
 * An approval record is created when an admin either approves or
 * rejects a vendor registration request. This ensures transparency,
 * traceability, and accountability in vendor moderation.
 *
 * This entity is used in:
 * - Vendor Approval Workflow (Admin Panel)
 * - Audit Logs and Platform Compliance
 * - Vendor onboarding history tracking
 *
 * Each vendor submission includes one approval entry to maintain
 * a clear audit trail and support administrative review processes.
 */
@Entity
@Table(name = "vendor_approval")
public class VendorApproval {

    /** Auto-generated unique ID for the approval record */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_id")
    private Long approvalId;

    /** The vendor who is being approved or rejected */
    @Column(name = "vendor_id")
    private Long vendorId;

    /** The admin (user ID) who approved or rejected the vendor */
    @Column(name = "approved_by")
    private Long approvedBy;

    /**
     * Approval decision made by the admin.
     * Expected values:
     * 
     *     APPROVED
     *     REJECTED
     *
     */
    @Column(name = "approval_status")
    private String approvalStatus;

    /** Optional explanation or comment provided by the admin */
    @Column(name = "remarks")
    private String remarks;

    /** Timestamp indicating when the vendor was approved or rejected */
    @Column(name = "approved_at")
    private LocalDateTime approvedAt;


    // Getters and Setters

    public Long getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(Long approvalId) {
        this.approvalId = approvalId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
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