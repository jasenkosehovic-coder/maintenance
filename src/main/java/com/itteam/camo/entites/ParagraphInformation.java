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
@Table(name = "paragraph_information"
    , catalog = "camo_maintenance"
)
public class ParagraphInformation implements java.io.Serializable {

  private int paragraphInformationId;
  private ComplianceTaskType complianceTaskType;
  private SiType siType;
  private String identifier;
  private String remark;
  private LocalDate thresholdDate;
  private Integer thresholdDays;
  private Float thresholdHours;
  private Integer toleranceCycles;
  private LocalDate toleranceDate;
  private Float toleranceHours;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;

  public ParagraphInformation() {
  }

  @Id
  @Column(name = "paragraph_information_id", unique = true, nullable = false)
  public int getParagraphInformationId() {
    return this.paragraphInformationId;
  }

  public void setParagraphInformationId(int paragraphInformationId) {
    this.paragraphInformationId = paragraphInformationId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "compliance_task_type_id")
  public ComplianceTaskType getComplianceTaskType() {
    return this.complianceTaskType;
  }

  public void setComplianceTaskType(ComplianceTaskType complianceTaskType) {
    this.complianceTaskType = complianceTaskType;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "si_type_id")
  public SiType getSiType() {
    return this.siType;
  }

  public void setSiType(SiType siType) {
    this.siType = siType;
  }

  @Column(name = "identifier")
  public String getIdentifier() {
    return this.identifier;
  }

  public void setIdentifier(String identifier) {
    this.identifier = identifier;
  }

  @Column(name = "remark", length = 65535)
  public String getRemark() {
    return this.remark;
  }

  public void setRemark(String remark) {
    this.remark = remark;
  }

  @Column(name = "threshold_date", length = 10)
  public LocalDate getThresholdDate() {
    return this.thresholdDate;
  }

  public void setThresholdDate(LocalDate thresholdDate) {
    this.thresholdDate = thresholdDate;
  }

  @Column(name = "threshold_days")
  public Integer getThresholdDays() {
    return this.thresholdDays;
  }

  public void setThresholdDays(Integer thresholdDays) {
    this.thresholdDays = thresholdDays;
  }

  @Column(name = "threshold_hours", precision = 12, scale = 0)
  public Float getThresholdHours() {
    return this.thresholdHours;
  }

  public void setThresholdHours(Float thresholdHours) {
    this.thresholdHours = thresholdHours;
  }

  @Column(name = "tolerance_cycles")
  public Integer getToleranceCycles() {
    return this.toleranceCycles;
  }

  public void setToleranceCycles(Integer toleranceCycles) {
    this.toleranceCycles = toleranceCycles;
  }

  @Column(name = "tolerance_date", length = 10)
  public LocalDate getToleranceDate() {
    return this.toleranceDate;
  }

  public void setToleranceDate(LocalDate toleranceDate) {
    this.toleranceDate = toleranceDate;
  }

  @Column(name = "tolerance_hours", precision = 12, scale = 0)
  public Float getToleranceHours() {
    return this.toleranceHours;
  }

  public void setToleranceHours(Float toleranceHours) {
    this.toleranceHours = toleranceHours;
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

}


