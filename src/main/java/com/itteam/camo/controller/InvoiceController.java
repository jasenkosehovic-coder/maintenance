package com.itteam.camo.controller;

import com.itteam.camo.dto.InvoiceHeaderRequestDTO;
import com.itteam.camo.dto.InvoiceHeaderResponseDTO;
import com.itteam.camo.dto.InvoiceItemRequestDTO;
import com.itteam.camo.dto.InvoiceItemResponseDTO;
import com.itteam.camo.service.InvoiceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    private static final Logger LOG = LoggerFactory.getLogger(InvoiceController.class);

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    // ─── Invoice Header endpoints ────────────────────────────────────────────────

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<InvoiceHeaderResponseDTO>> getInvoicesByUser(@PathVariable Integer userId) {
        LOG.debug("InvoiceController::getInvoicesByUser userId={}", userId);
        return ResponseEntity.ok(invoiceService.findInvoicesByUserId(userId));
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<InvoiceHeaderResponseDTO> createInvoice(
            @PathVariable Integer userId,
            @RequestBody InvoiceHeaderRequestDTO request) {
        LOG.debug("InvoiceController::createInvoice userId={}", userId);
        InvoiceHeaderResponseDTO saved = invoiceService.createInvoice(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/user/{userId}/{invoiceHeaderId}")
    public ResponseEntity<InvoiceHeaderResponseDTO> updateInvoice(
            @PathVariable Integer userId,
            @PathVariable Integer invoiceHeaderId,
            @RequestBody InvoiceHeaderRequestDTO request) {
        LOG.debug("InvoiceController::updateInvoice userId={} invoiceHeaderId={}", userId, invoiceHeaderId);
        InvoiceHeaderResponseDTO saved = invoiceService.updateInvoice(userId, invoiceHeaderId, request);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/user/{userId}/{invoiceHeaderId}")
    public ResponseEntity<Void> deleteInvoice(
            @PathVariable Integer userId,
            @PathVariable Integer invoiceHeaderId) {
        LOG.debug("InvoiceController::deleteInvoice userId={} invoiceHeaderId={}", userId, invoiceHeaderId);
        invoiceService.deleteInvoice(userId, invoiceHeaderId);
        return ResponseEntity.noContent().build();
    }

    // ─── Invoice Item endpoints ──────────────────────────────────────────────────

    @GetMapping("/{invoiceHeaderId}/items")
    public ResponseEntity<List<InvoiceItemResponseDTO>> getItemsByInvoice(@PathVariable Integer invoiceHeaderId) {
        LOG.debug("InvoiceController::getItemsByInvoice invoiceHeaderId={}", invoiceHeaderId);
        return ResponseEntity.ok(invoiceService.findItemsByInvoiceId(invoiceHeaderId));
    }

    @PostMapping("/{invoiceHeaderId}/items")
    public ResponseEntity<InvoiceItemResponseDTO> createItem(
            @PathVariable Integer invoiceHeaderId,
            @RequestBody InvoiceItemRequestDTO request) {
        LOG.debug("InvoiceController::createItem invoiceHeaderId={}", invoiceHeaderId);
        InvoiceItemResponseDTO saved = invoiceService.createItem(invoiceHeaderId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{invoiceHeaderId}/items/{invoiceItemId}")
    public ResponseEntity<InvoiceItemResponseDTO> updateItem(
            @PathVariable Integer invoiceHeaderId,
            @PathVariable Integer invoiceItemId,
            @RequestBody InvoiceItemRequestDTO request) {
        LOG.debug("InvoiceController::updateItem invoiceHeaderId={} invoiceItemId={}", invoiceHeaderId, invoiceItemId);
        InvoiceItemResponseDTO saved = invoiceService.updateItem(invoiceHeaderId, invoiceItemId, request);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{invoiceHeaderId}/items/{invoiceItemId}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Integer invoiceHeaderId,
            @PathVariable Integer invoiceItemId) {
        LOG.debug("InvoiceController::deleteItem invoiceHeaderId={} invoiceItemId={}", invoiceHeaderId, invoiceItemId);
        invoiceService.deleteItem(invoiceHeaderId, invoiceItemId);
        return ResponseEntity.noContent().build();
    }
}
