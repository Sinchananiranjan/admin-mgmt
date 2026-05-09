package com.project.admin.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.admin.dto.CustomerListDTO;
import com.project.admin.entity.Customer;
import com.project.admin.repository.CustomerRepository;
import com.project.admin.repository.OrderRepository;
import com.project.admin.service.CustomerService;

/**
 * Implementation of {@link CustomerService} providing business logic for
 * admin-side customer management.
 *
 * This service supports:
 * 
 *     Listing all customers with analytics (orders, total spent)
 *     Fetching detailed customer info
 *     Updating customer status (active/inactive)
 *     Updating full customer profile
 * 
 */
@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Retrieves all customers along with summarized analytics such as
     * total orders and total amount spent.
     */
    @Override
    public List<CustomerListDTO> getAllCustomers() {

        List<Customer> customers = customerRepository.findAllCustomers();
        List<CustomerListDTO> response = new ArrayList<>();

        for (Customer customer : customers) {
            CustomerListDTO dto = new CustomerListDTO();

            dto.setCustomerId(customer.getCustomerId());
            dto.setFullName(customer.getFullName());
            dto.setEmail(customer.getEmail());
            dto.setStatus(customer.getStatus());
            dto.setPhone(customer.getPhone());
            dto.setAddress(customer.getAddress());
            dto.setTotalOrders(
                orderRepository.countOrdersByCustomerId(customer.getCustomerId())
            );

            dto.setTotalSpent(
                orderRepository.sumOrdersByCustomerId(customer.getCustomerId())
            );

            response.add(dto);
        }
        return response;
    }

    /**
     * Retrieves detailed information of a customer by ID.
     *
     * @throws RuntimeException if the customer is not found
     */
    @Override
    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    /**
     * Updates the customer's active/inactive status.
     */
    @Override
    public void updateCustomerStatus(Long customerId, Boolean status) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setStatus(status);
        customerRepository.save(customer);
    }

    /**
     * Updates the full customer profile (name, email, phone, status, address).
     */
    @Override
    public Customer updateCustomer(Long customerId, Customer updatedCustomer) {

        Customer existing = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        existing.setFullName(updatedCustomer.getFullName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setPhone(updatedCustomer.getPhone());
        existing.setAddress(updatedCustomer.getAddress());
        existing.setStatus(updatedCustomer.getStatus());

        return customerRepository.save(existing);
    }
}