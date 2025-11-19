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
@Table(name = "compliance_task_type"
    , catalog = "camo_maintenance"
)
public class ComplianceTaskType implements java.io.Serializable {

  private Integer complianceTaskTypeId;
  private String name;
  private String description;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<ParagraphInformation> paragraphInformations = new HashSet<ParagraphInformation>(0);

  public ComplianceTaskType() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "compliance_task_type_id", unique = true, nullable = false)
  public Integer getComplianceTaskTypeId() {
    return this.complianceTaskTypeId;
  }

  public void setComplianceTaskTypeId(Integer complianceTaskTypeId) {
    this.complianceTaskTypeId = complianceTaskTypeId;
  }

  @Column(name = "name", nullable = false)
  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Column(name = "description", length = 65535)
  public String getDescription() {
    return this.description;
  }

  public void setDescription(String description) {
    this.description = description;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "complianceTaskType")
  public Set<ParagraphInformation> getParagraphInformations() {
    return this.paragraphInformations;
  }

  public void setParagraphInformations(Set<ParagraphInformation> paragraphInformations) {
    this.paragraphInformations = paragraphInformations;
  }

}


