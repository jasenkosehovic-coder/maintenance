package com.itteam.camo.repositories;

import com.itteam.camo.entities.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Integer> {

    List<InvoiceItem> findByInvoiceHeader_InvoiceHeaderIdOrderByArticleNameAsc(Integer invoiceHeaderId);

    Optional<InvoiceItem> findByInvoiceItemIdAndInvoiceHeader_InvoiceHeaderId(Integer invoiceItemId, Integer invoiceHeaderId);
}
