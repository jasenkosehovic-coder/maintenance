package com.itteam.camo.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "companies"
    , catalog = "camo_maintenance"
)
public class Companies implements java.io.Serializable {

  private int companyId;
  private String companyName;
  private String companyAddress;
  private String companyWeb;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private String companyOib;
  private String companyMail;
  private String companyCity;
  private Integer countryId;
  private Set<Aircraft> aircrafts = new HashSet<Aircraft>(0);
  private Set<Users> userses = new HashSet<Users>(0);

  public Companies() {
  }

  @Id
  @Column(name = "company_id", unique = true, nullable = false)
  public int getCompanyId() {
    return this.companyId;
  }

  public void setCompanyId(int companyId) {
    this.companyId = companyId;
  }

  @Column(name = "company_name", nullable = false)
  public String getCompanyName() {
    return this.companyName;
  }

  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }

  @Column(name = "company_address")
  public String getCompanyAddress() {
    return this.companyAddress;
  }

  public void setCompanyAddress(String companyAddress) {
    this.companyAddress = companyAddress;
  }

  @Column(name = "company_web")
  public String getCompanyWeb() {
    return this.companyWeb;
  }

  public void setCompanyWeb(String companyWeb) {
    this.companyWeb = companyWeb;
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

  @Column(name = "active", nullable = false)
  public boolean isActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @Column(name = "company_oib", length = 100)
  public String getCompanyOib() {
    return this.companyOib;
  }

  public void setCompanyOib(String companyOib) {
    this.companyOib = companyOib;
  }

  @Column(name = "company_mail", length = 100)
  public String getCompanyMail() {
    return this.companyMail;
  }

  public void setCompanyMail(String companyMail) {
    this.companyMail = companyMail;
  }

  @Column(name = "company_city", length = 100)
  public String getCompanyCity() {
    return this.companyCity;
  }

  public void setCompanyCity(String companyCity) {
    this.companyCity = companyCity;
  }

  @Column(name = "country_id")
  public Integer getCountryId() {
    return this.countryId;
  }

  public void setCountryId(Integer countryId) {
    this.countryId = countryId;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "companies")
  public Set<Aircraft> getAircrafts() {
    return this.aircrafts;
  }

  public void setAircrafts(Set<Aircraft> aircrafts) {
    this.aircrafts = aircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "companies")
  public Set<Users> getUserses() {
    return this.userses;
  }

  public void setUserses(Set<Users> userses) {
    this.userses = userses;
  }

}


