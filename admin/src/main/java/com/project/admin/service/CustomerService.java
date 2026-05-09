package com.project.admin.service;

import java.util.List;

import com.project.admin.dto.CustomerListDTO;
import com.project.admin.entity.Customer;

/**
 * Service interface for handling all customer-related operations
 * in the Admin Panel.
 *
 * This service provides functionality for:
 * 
 *    Fetching customer list with summarized analytics
 *    Fetching full customer details
 *    Activating/Deactivating customers
 *    Updating complete customer information
 * 
 */
public interface CustomerService {

    /**
     * Retrieves the complete list of customers with summary details.
     *
     * @return list of {@link CustomerListDTO}
     */
    List<CustomerListDTO> getAllCustomers();

    /**
     * Retrieves full details of a single customer.
     *
     * @param customerId ID of the customer
     * @return {@link Customer}
     */
    Customer getCustomerById(Long customerId);

    /**
     * Updates the active/inactive status of a customer.
     *
     * @param customerId ID of the customer
     * @param status     new status (true/false)
     */
    void updateCustomerStatus(Long customerId, Boolean status);

    /**
     * Updates complete customer profile information.
     *
     * @param customerId       ID of the customer
     * @param updatedCustomer  new data to update
     * @return updated {@link Customer}
     */
    Customer updateCustomer(Long customerId, Customer updatedCustomer);
}