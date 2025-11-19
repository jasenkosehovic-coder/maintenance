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
@Table(name = "paragraph_information_comp"
    , catalog = "camo_maintenance"
)
public class ParagraphInformationComp implements java.io.Serializable {

  private int paragraphInfoCompId;
  private Component component;
  private ParagraphStatusCode paragraphStatusCode;
  private SiDefinition siDefinition;
  private SiType siType;
  private String identifier;
  private String remarks;
  private Float lastAccHours;
  private Integer lastAccCycles;
  private LocalDate lastAccDate;
  private Float lastDueHours;
  private Integer lastDueCycles;
  private LocalDate lastDueDate;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;

  public ParagraphInformationComp() {
  }

  @Id
  @Column(name = "paragraph_info_comp_id", unique = true, nullable = false)
  public int getParagraphInfoCompId() {
    return this.paragraphInfoCompId;
  }

  public void setParagraphInfoCompId(int paragraphInfoCompId) {
    this.paragraphInfoCompId = paragraphInfoCompId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "component_id")
  public Component getComponent() {
    return this.component;
  }

  public void setComponent(Component component) {
    this.component = component;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "paragraph_status_code_id")
  public ParagraphStatusCode getParagraphStatusCode() {
    return this.paragraphStatusCode;
  }

  public void setParagraphStatusCode(ParagraphStatusCode paragraphStatusCode) {
    this.paragraphStatusCode = paragraphStatusCode;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "si_definition_id")
  public SiDefinition getSiDefinition() {
    return this.siDefinition;
  }

  public void setSiDefinition(SiDefinition siDefinition) {
    this.siDefinition = siDefinition;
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

  @Column(name = "remarks", length = 65535)
  public String getRemarks() {
    return this.remarks;
  }

  public void setRemarks(String remarks) {
    this.remarks = remarks;
  }

  @Column(name = "last_acc_hours", precision = 12, scale = 0)
  public Float getLastAccHours() {
    return this.lastAccHours;
  }

  public void setLastAccHours(Float lastAccHours) {
    this.lastAccHours = lastAccHours;
  }

  @Column(name = "last_acc_cycles")
  public Integer getLastAccCycles() {
    return this.lastAccCycles;
  }

  public void setLastAccCycles(Integer lastAccCycles) {
    this.lastAccCycles = lastAccCycles;
  }

  @Column(name = "last_acc_date", length = 10)
  public LocalDate getLastAccDate() {
    return this.lastAccDate;
  }

  public void setLastAccDate(LocalDate lastAccDate) {
    this.lastAccDate = lastAccDate;
  }

  @Column(name = "last_due_hours", precision = 12, scale = 0)
  public Float getLastDueHours() {
    return this.lastDueHours;
  }

  public void setLastDueHours(Float lastDueHours) {
    this.lastDueHours = lastDueHours;
  }

  @Column(name = "last_due_cycles")
  public Integer getLastDueCycles() {
    return this.lastDueCycles;
  }

  public void setLastDueCycles(Integer lastDueCycles) {
    this.lastDueCycles = lastDueCycles;
  }

  @Column(name = "last_due_date", length = 10)
  public LocalDate getLastDueDate() {
    return this.lastDueDate;
  }

  public void setLastDueDate(LocalDate lastDueDate) {
    this.lastDueDate = lastDueDate;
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


