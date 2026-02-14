package com.itteam.camo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "countries"
    , catalog = "camo_maintenance"
)
public class Countries implements java.io.Serializable {

  private int countryId;
  private String name;
  private String code;
  private String code3;
  private String numericCode;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private Set<Companies> companies = new HashSet<Companies>(0);

  public Countries() {
  }

  @Id
  @Column(name = "country_id", unique = true, nullable = false)
  public int getCountryId() {
    return this.countryId;
  }

  public void setCountryId(int countryId) {
    this.countryId = countryId;
  }

  @Column(name = "name", nullable = false)
  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Column(name = "code", nullable = false, length = 2)
  public String getCode() {
    return this.code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  @Column(name = "code3", length = 3)
  public String getCode3() {
    return this.code3;
  }

  public void setCode3(String code3) {
    this.code3 = code3;
  }

  @Column(name = "numeric_code", length = 3)
  public String getNumericCode() {
    return this.numericCode;
  }

  public void setNumericCode(String numericCode) {
    this.numericCode = numericCode;
  }

  @Column(name = "sys_created_by")
  public String getSysCreatedBy() {
    return this.sysCreatedBy;
  }

  public void setSysCreatedBy(String sysCreatedBy) {
    this.sysCreatedBy = sysCreatedBy;
  }

  @Column(name = "sys_created_date", length = 26)
  public LocalDateTime getSysCreatedDate() {
    return this.sysCreatedDate;
  }

  public void setSysCreatedDate(LocalDateTime sysCreatedDate) {
    this.sysCreatedDate = sysCreatedDate;
  }

  @Column(name = "sys_modified_by")
  public String getSysModifiedBy() {
    return this.sysModifiedBy;
  }

  public void setSysModifiedBy(String sysModifiedBy) {
    this.sysModifiedBy = sysModifiedBy;
  }

  @Column(name = "sys_modified_date", length = 26)
  public LocalDateTime getSysModifiedDate() {
    return this.sysModifiedDate;
  }

  public void setSysModifiedDate(LocalDateTime sysModifiedDate) {
    this.sysModifiedDate = sysModifiedDate;
  }

  @Column(name = "active", columnDefinition = "TINYINT(1) DEFAULT 1")
  public boolean isActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "country")
  public Set<Companies> getCompanies() {
    return this.companies;
  }

  public void setCompanies(Set<Companies> companies) {
    this.companies = companies;
  }
}
