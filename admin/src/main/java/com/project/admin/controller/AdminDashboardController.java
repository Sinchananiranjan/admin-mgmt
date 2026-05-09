package com.project.admin.controller;

import com.project.admin.dto.DashboardResponseDTO;
import com.project.admin.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsible for serving the Admin Dashboard data.
 *
 * <p>This controller exposes APIs related to platform-wide metrics such as:
 * total customers, total vendors, total revenue, total products,
 * uptime statistics, and active user counts.</p>
 *
 * <p>Base URL: <b>/admin</b></p>
 *
 * <p>CORS is enabled to allow frontend (React) applications to access this API.</p>
 */
@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminDashboardController {

    @Autowired
    private DashboardService dashboardService;

    /**
     * Retrieves all platform-level metrics displayed on the Admin Dashboard.
     *
     * This includes:
     * 
     *     Total number of customers
     *     Total number of vendors
     *     Total platform revenue
     *     Total number of products
     *     Server uptime
     *     System response time
     *     Number of active users
     * 
     *
     * @return {@link DashboardResponseDTO} containing all dashboard summary data.
     */
    @GetMapping("/dashboard")
    public DashboardResponseDTO getDashboard() {
        return dashboardService.getDashboardData();
    }
}