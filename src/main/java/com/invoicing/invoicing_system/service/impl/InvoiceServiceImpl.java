package com.invoicing.invoicing_system.service.impl;

import com.invoicing.invoicing_system.model.Address;
import com.invoicing.invoicing_system.model.Customer;
import com.invoicing.invoicing_system.model.Invoice;
import com.invoicing.invoicing_system.repository.AddressRepository;
import com.invoicing.invoicing_system.repository.CustomerRepository;
import com.invoicing.invoicing_system.repository.InvoiceRepository;
import com.invoicing.invoicing_system.service.InvoiceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private AddressRepository addressRepository;
    private CustomerRepository customerRepository;


    public InvoiceServiceImpl(InvoiceRepository invoiceRepository, AddressRepository billingAddressRepository, CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.addressRepository = billingAddressRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public Invoice create(Invoice invoice) {
        // If the Address Already exist, I just need to find it and pass it to the invoice repository
        if (invoice.getBillingAddress() != null && invoice.getBillingAddress().getId() != null) {
            Long addressId = invoice.getBillingAddress().getId();
            Address existingAddress = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("L'adresse avec l'ID " + addressId + " n'existe pas"));
                
            invoice.setBillingAddress(existingAddress);
        }

        if (invoice.getCustomer() != null && invoice.getCustomer().getId() != null) {
            Long customerId = invoice.getCustomer().getId();
            Customer existingCustomer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("L'adresse avec l'ID " + customerId + " n'existe pas"));
                
            invoice.setCustomer(existingCustomer);
        }

        return invoiceRepository.save(invoice);
    }

    @Override
    public Invoice update(Invoice invoice) {
        if (!invoiceRepository.existsById(invoice.getId())) {
            throw new RuntimeException("Invoice not found with id: " + invoice.getId());
        }
        return invoiceRepository.save(invoice);
    }

    @Override
    public void delete(Long id) {
        if (!invoiceRepository.existsById(id)) {
            throw new RuntimeException("Invoice not found with id: " + id);
        }
        invoiceRepository.deleteById(id);
    }

    // @Override
    // public Invoice getById(Long id) {
    //     Invoice invoice = invoiceRepository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + id));
    //     // Ensure InvoiceItems are loaded
    //     if (invoice.getInvoiceItems() != null) {
    //         invoice.getInvoiceItems().size();
    //     }
    //     return invoice;
    // }

    @Override
    public Invoice getById(Long id) {
        return invoiceRepository.findByIdWithItems(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + id));
    }

    // @Override
    // public List<Invoice> getAll() {
    //     List<Invoice> invoices = invoiceRepository.findAll();
    //     // Ensure InvoiceItems are loaded for all invoices
    //     invoices.forEach(invoice -> {
    //         if (invoice.getInvoiceItems() != null) {
    //             invoice.getInvoiceItems().size();
    //         }
    //     });
    //     return invoices;
    // }

    @Override
    public List<Invoice> getAll() {
        return invoiceRepository.findAllWithItems();
    }

    @Override
    public Page<Invoice> getAll(Pageable pageable) {
        return invoiceRepository.findAll(pageable);
    }
}
