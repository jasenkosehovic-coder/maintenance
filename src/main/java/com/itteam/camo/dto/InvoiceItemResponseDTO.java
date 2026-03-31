package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItemResponseDTO {

    private Integer invoiceItemId;
    private Integer invoiceHeaderId;
    private String articleCode;
    private String articleName;
    private BigDecimal quantity;
    private BigDecimal purchasePrice;
    private BigDecimal marginPercent;
    private BigDecimal priceWithoutVat;
    private BigDecimal vatRate;
    private BigDecimal mpcPrice;
    private BigDecimal totalAmount;
    private Boolean active;
    private String sysCreatedBy;
    private String sysModifiedBy;
}
