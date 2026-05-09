package com.project.admin.controller;

import com.project.admin.dto.PendingProductDTO;
import com.project.admin.service.ProductApprovalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsible for handling all admin-side Product Approval operations.
 *
 * Base URL:
 * 	/admin/products
 *
 * This controller provides endpoints for:
 * 
 *     Fetching all pending products submitted by vendors
 *     Approving a submitted product
 *     Rejecting a submitted product
 * 
 *
 * CORS is enabled to allow communication with the React frontend.
 */
@RestController
@RequestMapping("/admin/products")
@CrossOrigin(origins = "*")
public class AdminProductApprovalController {

    @Autowired
    private ProductApprovalService productApprovalService;

    /**
     * Retrieves the list of all products that are currently in <b>PENDING</b> status
     * and require admin approval.
     *
     * @return List of {@link PendingProductDTO} containing product details such as
     *         product name, vendor, price, category, status, and created date.
     */
    @GetMapping("/pending")
    public List<PendingProductDTO> getPendingProducts() {
        return productApprovalService.getPendingProducts();
    }

    /**
     * Approves a pending product. Once approved, the product becomes visible
     * and available in the marketplace for customers.
     *
     * @param productId ID of the product to approve.
     * @param remarks   Optional remarks provided by the admin.
     * @return Success message indicating approval is completed.
     */
    @PostMapping("/{productId}/approve")
    public String approveProduct(
            @PathVariable Long productId,
            @RequestParam(required = false) String remarks) {

        productApprovalService.approveProduct(productId, remarks);
        return "Product approved successfully";
    }

    /**
     * Rejects a pending product. Once rejected, the product will not appear
     * in the marketplace and will remain flagged in vendor records.
     *
     * @param productId ID of the product to reject.
     * @param remarks   Optional remarks describing the reason for rejection.
     * @return Success message indicating the rejection is completed.
     */
    @PostMapping("/{productId}/reject")
    public String rejectProduct(
            @PathVariable Long productId,
            @RequestParam(required = false) String remarks) {

        productApprovalService.rejectProduct(productId, remarks);
        return "Product rejected successfully";
    }
}