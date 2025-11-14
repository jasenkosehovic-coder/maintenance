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
@Table(name = "si_type"
    , catalog = "camo_maintenance"
)
public class SiType implements java.io.Serializable {

  private Integer siTypeId;
  private String type;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<SiDefinition> siDefinitions = new HashSet<SiDefinition>(0);
  private Set<ParagraphInformation> paragraphInformations = new HashSet<ParagraphInformation>(0);
  private Set<ParagraphInformationComp> paragraphInformationComps = new HashSet<ParagraphInformationComp>(0);

  public SiType() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "si_type_id", unique = true, nullable = false)
  public Integer getSiTypeId() {
    return this.siTypeId;
  }

  public void setSiTypeId(Integer siTypeId) {
    this.siTypeId = siTypeId;
  }

  @Column(name = "type")
  public String getType() {
    return this.type;
  }

  public void setType(String type) {
    this.type = type;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "siType")
  public Set<SiDefinition> getSiDefinitions() {
    return this.siDefinitions;
  }

  public void setSiDefinitions(Set<SiDefinition> siDefinitions) {
    this.siDefinitions = siDefinitions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "siType")
  public Set<ParagraphInformation> getParagraphInformations() {
    return this.paragraphInformations;
  }

  public void setParagraphInformations(Set<ParagraphInformation> paragraphInformations) {
    this.paragraphInformations = paragraphInformations;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "siType")
  public Set<ParagraphInformationComp> getParagraphInformationComps() {
    return this.paragraphInformationComps;
  }

  public void setParagraphInformationComps(Set<ParagraphInformationComp> paragraphInformationComps) {
    this.paragraphInformationComps = paragraphInformationComps;
  }

}


