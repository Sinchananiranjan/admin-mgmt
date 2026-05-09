package com.project.admin.service.impl;

import com.project.admin.dto.PendingProductDTO;
import com.project.admin.entity.Product;
import com.project.admin.entity.ProductApproval;
import com.project.admin.repository.ProductApprovalRepository;
import com.project.admin.repository.ProductRepository;
import com.project.admin.service.ProductApprovalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of {@link ProductApprovalService} handling the
 * admin-managed product approval workflow.
 * Supports:
 * 
 *     Listing pending products
 *     Approving products
 *     Rejecting products
 *     Storing approval history for audit purposes
 * 
 */
@Service
public class ProductApprovalServiceImpl implements ProductApprovalService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductApprovalRepository productApprovalRepository;

    /**
     * Fetches all products in PENDING status.
     */
    @Override
    public List<PendingProductDTO> getPendingProducts() {

        List<Product> products = productRepository.findByStatus("PENDING");
        List<PendingProductDTO> response = new ArrayList<>();

        for (Product product : products) {
            PendingProductDTO dto = new PendingProductDTO();
            dto.setProductId(product.getProductId());
            dto.setVendorId(product.getVendorId());
            dto.setProductName(product.getProductName());
            dto.setStatus(product.getStatus());
            response.add(dto);
        }
        return response;
    }

    /**
     * Approves a product and creates a record in product_approval table.
     */
    @Override
    public void approveProduct(Long productId, String remarks) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setStatus("ACTIVE");
        productRepository.save(product);

        ProductApproval approval = new ProductApproval();
        approval.setProductId(productId);
        approval.setApprovalStatus("APPROVED");
        approval.setRemarks(remarks);
        approval.setApprovedBy(1L); // dummy admin ID
        approval.setApprovedAt(LocalDateTime.now());

        productApprovalRepository.save(approval);
    }

    /**
     * Rejects a product and creates an approval record.
     */
    @Override
    public void rejectProduct(Long productId, String remarks) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setStatus("REJECTED");
        productRepository.save(product);

        ProductApproval approval = new ProductApproval();
        approval.setProductId(productId);
        approval.setApprovalStatus("REJECTED");
        approval.setRemarks(remarks);
        approval.setApprovedBy(1L);
        approval.setApprovedAt(LocalDateTime.now());

        productApprovalRepository.save(approval);
    }
}