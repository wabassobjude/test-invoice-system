package com.invoicing.invoicing_system.service;

import com.invoicing.invoicing_system.model.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface InvoiceService {
    Invoice create(Invoice invoice);
    Invoice update(Invoice invoice);
    void delete(Long id);
    Invoice getById(Long id);
    List<Invoice> getAll();
    Page<Invoice> getAll(Pageable pageable);
}
