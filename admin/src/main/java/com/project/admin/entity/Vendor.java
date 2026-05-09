package com.project.admin.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing a Vendor registered on the platform.
 *
 * This entity maps to the vendors table in the database.
 * A vendor is responsible for listing products, fulfilling orders,
 * and participating in marketplace operations.
 *
 * The vendor onboarding workflow typically includes:
 * - Vendor registration (pending status)
 * - Admin approval or rejection
 * - Vendor dashboard activation
 *
 * The status field determines the vendor's operational state:
 * - PENDING: Vendor has applied but is not yet reviewed
 * - APPROVED: Vendor is verified and active
 * - REJECTED: Vendor request was denied
 *
 * This entity is widely used in:
 * - Admin Vendor Management module
 * - Vendor reports and analytics
 * - Product approval and vendor-product relationship mapping
 */
@Entity
@Table(name = "vendors")
public class Vendor {

    /** Auto-generated unique ID for the vendor */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vendor_id")
    private Long vendorId;

    /** Business or individual name of the vendor */
    @Column(name = "vendor_name")
    private String vendorName;

    /** Email address registered by the vendor */
    @Column(name = "email")
    private String email;

    /**
     * Current status of the vendor.
     * Values may include:
     * 
     *     PENDING
     *     APPROVED
     *     REJECTED
     * 
     */
    @Column(name = "status")
    private String status;

    /** Date and time when the vendor account was created */
    @Column(name = "created_at")
    private LocalDateTime createdAt;


	@Column(name = "owner_name")
	private String ownerName;
		

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    public String getOwnerName() {
    	return ownerName;
    }

    public void setOwnerName(String ownerName) {
    	this.ownerName = ownerName;
    }

}