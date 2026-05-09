package com.project.admin.service.impl;

import com.project.admin.dto.DashboardResponseDTO;
import com.project.admin.repository.*;
import com.project.admin.service.DashboardService;
import com.project.admin.utils.ActiveUserTracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Service implementation responsible for generating real‑time metrics
 * displayed on the Admin Dashboard.
 *
 * This service aggregates platform‑wide statistics such as:
 * 
 *     Total registered customers
 *     Total approved vendors
 *     Total active products
 *     Total revenue generated
 *     Current platform uptime
 *     Backend response time for the dashboard API
 *     Real‑time active admin users (based on front‑end activity)
 * 
 * 
 *
 * The uptime is calculated relative to the moment the backend server
 * started, while response time is measured for each API invocation.
 * The active user count is maintained by {@link ActiveUserTracker}.
 */
@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ActiveUserTracker activeUserTracker;

    /** Timestamp representing when the backend application was started */
    private static final LocalDateTime SERVER_START_TIME = LocalDateTime.now();

    /**
     * Fetches real‑time summary metrics for the Admin Dashboard.
     *
     *The following operations are performed:
     * 
     *     Counts customers, vendors, products, and revenue via repositories
     *     Calculates system uptime using server start time
     *     Tracks active admin sessions
     *     Captures backend response time for this API call
     * 
     *
     * @return a populated {@link DashboardResponseDTO} containing live metrics
     */
    @Override
    public DashboardResponseDTO getDashboardData() {

        long start = System.currentTimeMillis(); 

        DashboardResponseDTO dto = new DashboardResponseDTO();

        
        dto.setTotalCustomers(customerRepository.countCustomers());
        dto.setTotalVendors(vendorRepository.countApprovedVendors());
        dto.setTotalProducts(productRepository.countActiveProducts());
        dto.setTotalRevenue(orderRepository.totalRevenue());

        
        Duration uptime = Duration.between(SERVER_START_TIME, LocalDateTime.now());
        dto.setUptime(
            uptime.toHours() + "h " +
            uptime.toMinutesPart() + "m " +
            uptime.toSecondsPart() + "s"
        );

        
        dto.setActiveUsers(activeUserTracker.getActiveUsers());

       
        long end = System.currentTimeMillis();
        dto.setResponseTime((end - start) + "ms");

        return dto;
    }
}