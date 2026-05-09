package com.project.admin.service;

import com.project.admin.dto.PendingProductDTO;
import java.util.List;

/**
 * Service interface for handling the product approval workflow.
 *
 * Used in the Admin Product Approval module for:
 * 
 *     Fetching pending product submissions
 *     Approving a product
 *     Rejecting a product
 * 
 */
public interface ProductApprovalService {

    /**
     * Retrieves all products that are currently pending admin review.
     *
     * @return list of {@link PendingProductDTO}
     */
    List<PendingProductDTO> getPendingProducts();

    /**
     * Approves a vendor-submitted product.
     *
     * @param productId ID of the product
     * @param remarks   optional admin remarks
     */
    void approveProduct(Long productId, String remarks);

    /**
     * Rejects a vendor-submitted product.
     *
     * @param productId ID of the product
     * @param remarks   optional admin remarks
     */
    void rejectProduct(Long productId, String remarks);
}