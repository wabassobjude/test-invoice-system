package com.invoicing.invoicing_system.repository;

import com.invoicing.invoicing_system.model.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Page<Invoice> findByInvoiceNumberContaining(String invoiceNumber, Pageable pageable);
}
