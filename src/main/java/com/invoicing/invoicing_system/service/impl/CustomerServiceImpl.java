package com.invoicing.invoicing_system.service.impl;

import com.invoicing.invoicing_system.model.Address;
import com.invoicing.invoicing_system.model.Customer;
import com.invoicing.invoicing_system.repository.AddressRepository;
import com.invoicing.invoicing_system.repository.CustomerRepository;
import com.invoicing.invoicing_system.service.CustomerService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private AddressRepository addressRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository, AddressRepository customerAddressRepository) {
        this.customerRepository = customerRepository;
        this.addressRepository = customerAddressRepository;
    }

    @Override
    public Customer create(Customer customer) {
        
        // If the Address Already exist, I just need to find it and pass it to the customer repository
        if (customer.getAddress() != null && customer.getAddress().getId() != null) {
            Long addressId = customer.getAddress().getId();
            Address existingAddress = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("L'adresse avec l'ID " + addressId + " n'existe pas"));
                
            customer.setAddress(existingAddress);
        }

        return customerRepository.save(customer);
    }

    @Override
    public Customer update(Customer customer) {
        if (!customerRepository.existsById(customer.getId())) {
            throw new RuntimeException("Customer not found with id: " + customer.getId());
        }
        return customerRepository.save(customer);
    }

    @Override
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    @Override
    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.findAll();
    }
}
