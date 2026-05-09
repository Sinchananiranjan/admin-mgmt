package com.project.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.admin.dto.CustomerListDTO;
import com.project.admin.entity.Customer;
import com.project.admin.service.CustomerService;

/**
 * Controller for handling all Admin-side Customer Management operations.
 * 
 * Base URL: /admin/customers
 *
 * This controller provides:
 * 1. Fetching all customers (summary list)
 * 2. Fetching a single customer's detailed information
 * 3. Activating/Deactivating a customer
 * 4. Updating customer details (Edit Customer)
 */
@RestController
@RequestMapping("/admin/customers")
@CrossOrigin(origins = "*")
public class AdminCustomerController {

    @Autowired
    private CustomerService customerService;

    /**
     * Retrieves the complete list of customers along with summary information.
     * 
     * @return List of CustomerListDTO containing customer info, total orders, total spent.
     */
    @GetMapping
    public List<CustomerListDTO> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    /**
     * Retrieves the full details of a single customer.
     *
     * @param customerId ID of the customer to fetch.
     * @return Customer object containing detailed information.
     */
    @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable Long customerId) {
        return customerService.getCustomerById(customerId);
    }

    /**
     * Updates the active/inactive status of a customer account.
     *
     * @param customerId ID of the customer to update.
     * @param status     New status (true = active, false = inactive).
     */
    @PatchMapping("/{customerId}/status")
    public void updateCustomerStatus(
            @PathVariable Long customerId,
            @RequestParam Boolean status) {
        customerService.updateCustomerStatus(customerId, status);
    }

    /**
     * Updates complete customer details (Edit Customer modal).
     *
     * @param customerId       ID of the customer to update.
     * @param updatedCustomer  Customer object containing updated fields.
     * @return The updated Customer entity after saving.
     */
    @PutMapping("/{customerId}")
    public Customer updateCustomer(
            @PathVariable Long customerId,
            @RequestBody Customer updatedCustomer) {
        return customerService.updateCustomer(customerId, updatedCustomer);
    }
}
