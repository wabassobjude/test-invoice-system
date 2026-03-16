package com.invoicing.invoicing_system.service;

import com.invoicing.invoicing_system.model.InvoiceItem;
import java.util.List;

public interface InvoiceItemService {
    InvoiceItem create(InvoiceItem invoiceItem);
    InvoiceItem update(InvoiceItem invoiceItem);
    void delete(Long id);
    InvoiceItem getById(Long id);
    List<InvoiceItem> getAll();
}
