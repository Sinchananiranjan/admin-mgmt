package com.project.admin.service.impl;

import com.project.admin.dto.VendorListDTO;
import com.project.admin.entity.*;
import com.project.admin.repository.*;
import com.project.admin.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Implementation of {@link VendorService} handling the vendor onboarding
 * workflow, vendor listing, and related analytics.
 *
 * Supports:
 * 
 *     Listing all vendors with performance metrics
 *     Fetching pending vendors
 *     Approving vendor applications
 *     Rejecting vendor applications
 *     Storing approval history
 * 
 */
@Service
public class VendorServiceImpl implements VendorService {

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private VendorApprovalRepository vendorApprovalRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Returns a list of all vendors along with total products,
     * orders, and revenue earned.
     */
    @Override
    public List<VendorListDTO> getAllVendors() {

        List<Vendor> vendors = vendorRepository.findAll();
        List<VendorListDTO> response = new ArrayList<>();

        for (Vendor vendor : vendors) {
            VendorListDTO dto = new VendorListDTO();
        
           
            dto.setVendorId(vendor.getVendorId());
            dto.setVendorName(vendor.getVendorName());
            dto.setEmail(vendor.getEmail());
            dto.setStatus(vendor.getStatus());
            dto.setOwnerName(vendor.getOwnerName());
            dto.setTotalProducts(
                productRepository.countProductsByVendorId(vendor.getVendorId())
            );

            dto.setTotalOrders(
                orderRepository.countOrdersByVendorId(vendor.getVendorId())
            );

            dto.setTotalRevenue(
                orderRepository.sumRevenueByVendorId(vendor.getVendorId())
            );
            List<VendorApproval> approvals = vendorApprovalRepository
                    .findByVendorIdOrderByApprovedAtDesc(vendor.getVendorId());

            if (!approvals.isEmpty()) {
                dto.setApprovedAt(approvals.get(0).getApprovedAt());
            } 
            response.add(dto);
           
            
        }
        return response;
        
        
    }

    /**
     * Returns all vendors in PENDING status.
     */
    @Override
    public List<Vendor> getPendingVendors() {
        return vendorRepository.findByStatus("PENDING");
    }

    /**
     * Approves a vendor application and stores an approval record.
     */
    @Override
    public void approveVendor(Long vendorId, String remarks) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        vendor.setStatus("APPROVED");
        vendorRepository.save(vendor);

        VendorApproval approval = new VendorApproval();
        approval.setVendorId(vendorId);
        approval.setApprovalStatus("APPROVED");
        approval.setApprovedBy(1L);  // dummy admin ID
        approval.setRemarks(remarks);
        approval.setApprovedAt(LocalDateTime.now());

        vendorApprovalRepository.save(approval);
    }

    /**
     * Rejects a vendor application and stores rejection details.
     */
    @Override
    public void rejectVendor(Long vendorId, String remarks) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        vendor.setStatus("REJECTED");
        vendorRepository.save(vendor);

        VendorApproval approval = new VendorApproval();
        approval.setVendorId(vendorId);
        approval.setApprovalStatus("REJECTED");
        approval.setApprovedBy(1L);
        approval.setRemarks(remarks);
        approval.setApprovedAt(LocalDateTime.now());

        vendorApprovalRepository.save(approval);
    }
}