package com.invoicing.invoicing_system.controller;

import com.invoicing.invoicing_system.model.InvoiceItem;
import com.invoicing.invoicing_system.service.InvoiceItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/invoice-items")
public class InvoiceItemController {
    private final InvoiceItemService invoiceItemService;

    public InvoiceItemController(InvoiceItemService invoiceItemService) {
        this.invoiceItemService = invoiceItemService;
    }

    @PostMapping("/create")
    public ResponseEntity<InvoiceItem> create(@RequestBody InvoiceItem invoiceItem) {
        InvoiceItem createdInvoiceItem = invoiceItemService.create(invoiceItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdInvoiceItem);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<InvoiceItem>> getAll() {
        List<InvoiceItem> invoiceItems = invoiceItemService.getAll();
        return ResponseEntity.ok(invoiceItems);
    }

    @GetMapping("/get-one/{id}")
    public ResponseEntity<InvoiceItem> getOne(@PathVariable Long id) {
        InvoiceItem invoiceItem = invoiceItemService.getById(id);
        return ResponseEntity.ok(invoiceItem);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<InvoiceItem> update(@PathVariable Long id, @RequestBody InvoiceItem invoiceItem) {
        InvoiceItem updatedInvoiceItem = invoiceItemService.update(invoiceItem);
        return ResponseEntity.ok(updatedInvoiceItem);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        invoiceItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
