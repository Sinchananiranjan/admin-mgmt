package com.project.admin.service;

import com.project.admin.dto.DashboardResponseDTO;

/**
 * Service interface responsible for fetching high-level
 * platform metrics displayed on the Admin Dashboard.
 *
 * These metrics include:
 *		Total customers
 *     	Total vendors
 *      Total revenue
 *      Total products
 *     	Platform uptime
 *     	Response time
 *      Active user count
 *      Other real-time statistics
 */
public interface DashboardService {

    /**
     * Fetches the complete dashboard summary metrics.
     *
     * @return {@link DashboardResponseDTO} containing all dashboard values
     */
    DashboardResponseDTO getDashboardData();
}