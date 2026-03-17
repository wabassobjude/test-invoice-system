package com.invoicing.invoicing_system.repository;

import com.invoicing.invoicing_system.model.Invoice;

import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Page<Invoice> findByInvoiceNumberContaining(String invoiceNumber, Pageable pageable);

    @Query("SELECT i FROM Invoice i LEFT JOIN FETCH i.invoiceItems WHERE i.id = :id")
    Optional<Invoice> findByIdWithItems(@Param("id") Long id);

    @Query("SELECT DISTINCT i FROM Invoice i LEFT JOIN FETCH i.invoiceItems")
    List<Invoice> findAllWithItems();
}
