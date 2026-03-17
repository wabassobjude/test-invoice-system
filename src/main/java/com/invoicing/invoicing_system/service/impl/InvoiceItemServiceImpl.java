package com.invoicing.invoicing_system.service.impl;

import com.invoicing.invoicing_system.model.Invoice;
import com.invoicing.invoicing_system.model.InvoiceItem;
import com.invoicing.invoicing_system.repository.InvoiceItemRepository;
import com.invoicing.invoicing_system.repository.InvoiceRepository;
import com.invoicing.invoicing_system.service.InvoiceItemService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InvoiceItemServiceImpl implements InvoiceItemService {
    private final InvoiceItemRepository invoiceItemRepository;
    private InvoiceRepository invoiceRepository;

    public InvoiceItemServiceImpl(InvoiceItemRepository invoiceItemRepository,InvoiceRepository invoiceRepository) {
        this.invoiceItemRepository = invoiceItemRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public InvoiceItem create(InvoiceItem invoiceItem) {

        if(invoiceItem.getInvoice() != null){
            Long InvoiceId = invoiceItem.getInvoice().getId();
            Invoice existingInvoice = this.invoiceRepository.findById(InvoiceId)
            .orElseThrow(() -> new RuntimeException("La facture avec l'ID " + InvoiceId + " n'existe pas"));

            invoiceItem.setInvoice(existingInvoice);
        }

        invoiceItem.calculateTotalPrice();
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public List<InvoiceItem> getAll() {
        return invoiceItemRepository.findAll();
    }

    @Override
    public InvoiceItem getById(Long id) {
        return invoiceItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("InvoiceItem not found with id: " + id));
    }

    @Override
    public InvoiceItem update(InvoiceItem invoiceItem) {
        Long id = invoiceItem.getId();
        if (id == null || !invoiceItemRepository.existsById(id)) {
            throw new RuntimeException("InvoiceItem not found with id: " + id);
        }
        invoiceItem.calculateTotalPrice();
        return invoiceItemRepository.save(invoiceItem);
    }

    @Override
    public void delete(Long id) {
        if (!invoiceItemRepository.existsById(id)) {
            throw new RuntimeException("InvoiceItem not found with id: " + id);
        }
        invoiceItemRepository.deleteById(id);
    }
}
