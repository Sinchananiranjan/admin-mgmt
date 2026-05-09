package com.project.admin.controller;

import com.project.admin.dto.VendorListDTO;
import com.project.admin.entity.Vendor;
import com.project.admin.service.VendorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsible for all Admin-side Vendor Management operations.
 *
 * Base URL: /admin/vendors
 *
 * This controller provides administrative tools for:
 * 
 *     Viewing all vendors registered on the platform
 *     Viewing vendors pending approval
 *     Approving vendor registration
 *     Rejecting vendor registration
 * 
 *
 * CORS is enabled so that the React Admin Panel can access these APIs.
 */
@RestController
@RequestMapping("/admin/vendors")
@CrossOrigin(origins = "*")
public class AdminVendorController {

    @Autowired
    private VendorService vendorService;

    /**
     * Retrieves the list of all vendors (approved, pending, and rejected)
     * with aggregated details like total products, revenue, orders, etc.,
     * depending on the DTO implementation.
     *
     * @return A list of {@link VendorListDTO} containing vendor summary information.
     */
    @GetMapping
    public List<VendorListDTO> getAllVendors() {
        return vendorService.getAllVendors();
    }

    /**
     * Retrieves a list of vendors whose status is currently <b>PENDING</b>.
     * These vendors are awaiting review by the admin.
     *
     * @return A list of {@link Vendor} entities in PENDING status.
     */
    @GetMapping("/pending")
    public List<Vendor> getPendingVendors() {
        return vendorService.getPendingVendors();
    }

    /**
     * Approves a vendor's registration request.
     * Once approved, the vendor will be able to add products, 
     * receive orders, and use the vendor dashboard.
     *
     * @param vendorId ID of the vendor to approve.
     * @param remarks  Optional remarks provided by the admin.
     * @return A success message confirming the approval.
     */
    @PostMapping("/{vendorId}/approve")
    public String approveVendor(
            @PathVariable Long vendorId,
            @RequestParam(required = false) String remarks) {

        vendorService.approveVendor(vendorId, remarks);
        return "Vendor approved successfully";
    }

    /**
     * Rejects a vendor's registration request.
     * The vendor will NOT be allowed to list products or access vendor features.
     *
     * @param vendorId ID of the vendor to reject.
     * @param remarks  Optional remarks provided by the admin giving reason for rejection.
     * @return A success message confirming the rejection.
     */
    @PostMapping("/{vendorId}/reject")
    public String rejectVendor(
            @PathVariable Long vendorId,
            @RequestParam(required = false) String remarks) {

        vendorService.rejectVendor(vendorId, remarks);
        return "Vendor rejected successfully";
    }
}