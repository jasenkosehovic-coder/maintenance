package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItemRequestDTO {

    private String articleCode;
    private String articleName;
    private BigDecimal quantity;
    private BigDecimal purchasePrice;
    private BigDecimal marginPercent;
    private BigDecimal vatRate;
    private Boolean active;
}
