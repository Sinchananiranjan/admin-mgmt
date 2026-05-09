package com.project.admin.service;

import com.project.admin.dto.VendorListDTO;
import com.project.admin.entity.Vendor;
import java.util.List;

/**
 * Service interface for handling all vendor-related operations
 * on the Admin Panel.
 *
 * Includes:
 * 
 *     Fetching all vendors with their analytics
 *     Fetching pending vendors
 *     Approving vendor onboarding requests
 *     Rejecting vendor registration requests
 *
 */
public interface VendorService {

    /**
     * Returns summary details of all vendors.
     *
     * @return list of {@link VendorListDTO}
     */
    List<VendorListDTO> getAllVendors();

    /**
     * Returns all vendors who are in PENDING status.
     *
     * @return list of {@link Vendor}
     */
    List<Vendor> getPendingVendors();

    /**
     * Approves a vendor registration request.
     *
     *  vendorId ID of the vendor
     *  remarks  optional admin comments
     */
    void approveVendor(Long vendorId, String remarks);

    /**
     * Rejects a vendor registration request.
     *
     *  vendorId ID of the vendor
     *  remarks  optional admin comments
     */
    void rejectVendor(Long vendorId, String remarks);
}
