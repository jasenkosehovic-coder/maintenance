package com.itteam.camo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "invoice_header", catalog = "camo_maintenance")
public class InvoiceHeader implements java.io.Serializable {

    private Integer invoiceHeaderId;
    private Users users;
    private Companies companies;
    private String invoiceNumber;
    private LocalDate invoiceDate;
    private String supplierName;
    private String description;
    private BigDecimal vatRate;
    private BigDecimal totalAmountWithoutVat;
    private BigDecimal totalAmountWithVat;
    private Boolean active;
    private String sysCreatedBy;
    @CreatedDate
    @Column(name = "sys_created_date", nullable = false, updatable = false)
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    @LastModifiedDate
    @Column(name = "sys_modified_date")
    private LocalDateTime sysModifiedDate;
    private Set<InvoiceItem> invoiceItems = new HashSet<>(0);

    public InvoiceHeader() {
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "invoice_header_id", unique = true, nullable = false)
    public Integer getInvoiceHeaderId() {
        return invoiceHeaderId;
    }

    public void setInvoiceHeaderId(Integer invoiceHeaderId) {
        this.invoiceHeaderId = invoiceHeaderId;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    public Companies getCompanies() {
        return companies;
    }

    public void setCompanies(Companies companies) {
        this.companies = companies;
    }

    @Column(name = "invoice_number", nullable = false, length = 100)
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    @Column(name = "invoice_date", nullable = false, length = 10)
    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    @Column(name = "supplier_name", nullable = false, length = 255)
    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    @Column(name = "description", length = 500)
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(name = "vat_rate", precision = 5, scale = 2)
    public BigDecimal getVatRate() {
        return vatRate;
    }

    public void setVatRate(BigDecimal vatRate) {
        this.vatRate = vatRate;
    }

    @Column(name = "total_amount_without_vat", precision = 15, scale = 2)
    public BigDecimal getTotalAmountWithoutVat() {
        return totalAmountWithoutVat;
    }

    public void setTotalAmountWithoutVat(BigDecimal totalAmountWithoutVat) {
        this.totalAmountWithoutVat = totalAmountWithoutVat;
    }

    @Column(name = "total_amount_with_vat", precision = 15, scale = 2)
    public BigDecimal getTotalAmountWithVat() {
        return totalAmountWithVat;
    }

    public void setTotalAmountWithVat(BigDecimal totalAmountWithVat) {
        this.totalAmountWithVat = totalAmountWithVat;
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "invoiceHeader")
    public Set<InvoiceItem> getInvoiceItems() {
        return invoiceItems;
    }

    public void setInvoiceItems(Set<InvoiceItem> invoiceItems) {
        this.invoiceItems = invoiceItems;
    }
}
