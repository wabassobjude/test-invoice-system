package com.invoicing.invoicing_system.service.impl;

import com.invoicing.invoicing_system.model.InvoiceItem;
import com.invoicing.invoicing_system.repository.InvoiceItemRepository;
import com.invoicing.invoicing_system.service.InvoiceItemService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InvoiceItemServiceImpl implements InvoiceItemService {
    private final InvoiceItemRepository invoiceItemRepository;

    public InvoiceItemServiceImpl(InvoiceItemRepository invoiceItemRepository) {
        this.invoiceItemRepository = invoiceItemRepository;
    }

    @Override
    public InvoiceItem create(InvoiceItem invoiceItem) {
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public InvoiceItem update(InvoiceItem invoiceItem) {
        if (!invoiceItemRepository.existsById(invoiceItem.getId())) {
            throw new RuntimeException("InvoiceItem not found with id: " + invoiceItem.getId());
        }
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public void delete(Long id) {
        if (!invoiceItemRepository.existsById(id)) {
            throw new RuntimeException("InvoiceItem not found with id: " + id);
        }
        invoiceItemRepository.deleteById(id);
    }

    @Override
    public InvoiceItem getById(Long id) {
        return invoiceItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("InvoiceItem not found with id: " + id));
    }

    @Override
    public List<InvoiceItem> getAll() {
        return invoiceItemRepository.findAll();
    }
}
