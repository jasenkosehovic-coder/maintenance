package com.itteam.camo.repositories;

import com.itteam.camo.entities.InvoiceHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceHeaderRepository extends JpaRepository<InvoiceHeader, Integer> {

    List<InvoiceHeader> findByUsers_UserIdOrderByInvoiceDateDesc(Integer userId);

    Optional<InvoiceHeader> findByInvoiceHeaderIdAndUsers_UserId(Integer invoiceHeaderId, Integer userId);
}
