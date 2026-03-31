package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceHeaderResponseDTO {

    private Integer invoiceHeaderId;
    private String invoiceNumber;
    private LocalDate invoiceDate;
    private String supplierName;
    private String description;
    private BigDecimal vatRate;
    private BigDecimal totalAmountWithoutVat;
    private BigDecimal totalAmountWithVat;
    private Boolean active;
    private String sysCreatedBy;
    private String sysModifiedBy;
}
