package com.invoicing.invoicing_system.service;

import com.invoicing.invoicing_system.model.Customer;
import java.util.List;

public interface CustomerService {
    Customer create(Customer customer);
    Customer update(Customer customer);
    void delete(Long id);
    Customer getById(Long id);
    List<Customer> getAll();
}
