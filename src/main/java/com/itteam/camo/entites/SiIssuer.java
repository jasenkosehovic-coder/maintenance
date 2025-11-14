package com.itteam.camo.entites;

import static jakarta.persistence.GenerationType.IDENTITY;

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
@Table(name = "si_issuer"
    , catalog = "camo_maintenance"
)
public class SiIssuer implements java.io.Serializable {

  private Integer siIssuerId;
  private String issuer;
  private String issuerShorthand;
  private String website;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<SiDefinition> siDefinitions = new HashSet<SiDefinition>(0);

  public SiIssuer() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "si_issuer_id", unique = true, nullable = false)
  public Integer getSiIssuerId() {
    return this.siIssuerId;
  }

  public void setSiIssuerId(Integer siIssuerId) {
    this.siIssuerId = siIssuerId;
  }

  @Column(name = "issuer")
  public String getIssuer() {
    return this.issuer;
  }

  public void setIssuer(String issuer) {
    this.issuer = issuer;
  }

  @Column(name = "issuer_shorthand")
  public String getIssuerShorthand() {
    return this.issuerShorthand;
  }

  public void setIssuerShorthand(String issuerShorthand) {
    this.issuerShorthand = issuerShorthand;
  }

  @Column(name = "website")
  public String getWebsite() {
    return this.website;
  }

  public void setWebsite(String website) {
    this.website = website;
  }

  @Column(name = "sys_created_by")
  public String getSysCreatedBy() {
    return this.sysCreatedBy;
  }

  public void setSysCreatedBy(String sysCreatedBy) {
    this.sysCreatedBy = sysCreatedBy;
  }

  @Column(name = "sys_created_date", length = 19)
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

  @Column(name = "sys_modified_date", length = 19)
  public LocalDateTime getSysModifiedDate() {
    return this.sysModifiedDate;
  }

  public void setSysModifiedDate(LocalDateTime sysModifiedDate) {
    this.sysModifiedDate = sysModifiedDate;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "siIssuer")
  public Set<SiDefinition> getSiDefinitions() {
    return this.siDefinitions;
  }

  public void setSiDefinitions(Set<SiDefinition> siDefinitions) {
    this.siDefinitions = siDefinitions;
  }

}


