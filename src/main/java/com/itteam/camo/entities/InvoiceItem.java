package com.itteam.camo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.GenerationType.IDENTITY;

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "invoice_item", catalog = "camo_maintenance")
public class InvoiceItem implements java.io.Serializable {

    private Integer invoiceItemId;
    private InvoiceHeader invoiceHeader;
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
    @CreatedDate
    @Column(name = "sys_created_date", nullable = false, updatable = false)
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    @LastModifiedDate
    @Column(name = "sys_modified_date")
    private LocalDateTime sysModifiedDate;

    public InvoiceItem() {
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "invoice_item_id", unique = true, nullable = false)
    public Integer getInvoiceItemId() {
        return invoiceItemId;
    }

    public void setInvoiceItemId(Integer invoiceItemId) {
        this.invoiceItemId = invoiceItemId;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_header_id", nullable = false)
    public InvoiceHeader getInvoiceHeader() {
        return invoiceHeader;
    }

    public void setInvoiceHeader(InvoiceHeader invoiceHeader) {
        this.invoiceHeader = invoiceHeader;
    }

    @Column(name = "article_code", length = 100)
    public String getArticleCode() {
        return articleCode;
    }

    public void setArticleCode(String articleCode) {
        this.articleCode = articleCode;
    }

    @Column(name = "article_name", nullable = false, length = 255)
    public String getArticleName() {
        return articleName;
    }

    public void setArticleName(String articleName) {
        this.articleName = articleName;
    }

    @Column(name = "quantity", nullable = false, precision = 15, scale = 4)
    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    @Column(name = "purchase_price", nullable = false, precision = 15, scale = 4)
    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    @Column(name = "margin_percent", precision = 5, scale = 2)
    public BigDecimal getMarginPercent() {
        return marginPercent;
    }

    public void setMarginPercent(BigDecimal marginPercent) {
        this.marginPercent = marginPercent;
    }

    @Column(name = "price_without_vat", precision = 15, scale = 4)
    public BigDecimal getPriceWithoutVat() {
        return priceWithoutVat;
    }

    public void setPriceWithoutVat(BigDecimal priceWithoutVat) {
        this.priceWithoutVat = priceWithoutVat;
    }

    @Column(name = "vat_rate", precision = 5, scale = 2)
    public BigDecimal getVatRate() {
        return vatRate;
    }

    public void setVatRate(BigDecimal vatRate) {
        this.vatRate = vatRate;
    }

    @Column(name = "mpc_price", precision = 15, scale = 4)
    public BigDecimal getMpcPrice() {
        return mpcPrice;
    }

    public void setMpcPrice(BigDecimal mpcPrice) {
        this.mpcPrice = mpcPrice;
    }

    @Column(name = "total_amount", precision = 15, scale = 4)
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Column(name = "active")
    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Column(name = "sys_created_by", length = 55)
    public String getSysCreatedBy() {
        return sysCreatedBy;
    }

    public void setSysCreatedBy(String sysCreatedBy) {
        this.sysCreatedBy = sysCreatedBy;
    }

    @Column(name = "sys_created_date")
    public LocalDateTime getSysCreatedDate() {
        return sysCreatedDate;
    }

    public void setSysCreatedDate(LocalDateTime sysCreatedDate) {
        this.sysCreatedDate = sysCreatedDate;
    }

    @Column(name = "sys_modified_by", length = 55)
    public String getSysModifiedBy() {
        return sysModifiedBy;
    }

    public void setSysModifiedBy(String sysModifiedBy) {
        this.sysModifiedBy = sysModifiedBy;
    }

    @Column(name = "sys_modified_date")
    public LocalDateTime getSysModifiedDate() {
        return sysModifiedDate;
    }

    public void setSysModifiedDate(LocalDateTime sysModifiedDate) {
        this.sysModifiedDate = sysModifiedDate;
    }
}
