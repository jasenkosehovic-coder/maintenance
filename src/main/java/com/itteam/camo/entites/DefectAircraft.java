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
@Table(name = "defect_aircraft"
    , catalog = "camo_maintenance"
)
public class DefectAircraft implements java.io.Serializable {

  private int defectId;
  private Aircraft aircraft;
  private Skill skill;
  private String ata;
  private String defectDescription;
  private String defectStatus;
  private String defectTitle;
  private LocalDate date;
  private String defectSource;
  private Integer dueCycles;
  private LocalDate dueDate;
  private Float dueHours;
  private String melNumber;
  private String rectification;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;

  public DefectAircraft() {
  }

  @Id
  @Column(name = "defect_id", unique = true, nullable = false)
  public int getDefectId() {
    return this.defectId;
  }

  public void setDefectId(int defectId) {
    this.defectId = defectId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "aircraft_id", nullable = false)
  public Aircraft getAircraft() {
    return this.aircraft;
  }

  public void setAircraft(Aircraft aircraft) {
    this.aircraft = aircraft;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "skill_id")
  public Skill getSkill() {
    return this.skill;
  }

  public void setSkill(Skill skill) {
    this.skill = skill;
  }

  @Column(name = "ata")
  public String getAta() {
    return this.ata;
  }

  public void setAta(String ata) {
    this.ata = ata;
  }

  @Column(name = "defect_description", length = 65535)
  public String getDefectDescription() {
    return this.defectDescription;
  }

  public void setDefectDescription(String defectDescription) {
    this.defectDescription = defectDescription;
  }

  @Column(name = "defect_status")
  public String getDefectStatus() {
    return this.defectStatus;
  }

  public void setDefectStatus(String defectStatus) {
    this.defectStatus = defectStatus;
  }

  @Column(name = "defect_title")
  public String getDefectTitle() {
    return this.defectTitle;
  }

  public void setDefectTitle(String defectTitle) {
    this.defectTitle = defectTitle;
  }

  @Column(name = "date", length = 10)
  public LocalDate getDate() {
    return this.date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  @Column(name = "defect_source")
  public String getDefectSource() {
    return this.defectSource;
  }

  public void setDefectSource(String defectSource) {
    this.defectSource = defectSource;
  }

  @Column(name = "due_cycles")
  public Integer getDueCycles() {
    return this.dueCycles;
  }

  public void setDueCycles(Integer dueCycles) {
    this.dueCycles = dueCycles;
  }

  @Column(name = "due_date", length = 10)
  public LocalDate getDueDate() {
    return this.dueDate;
  }

  public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
  }

  @Column(name = "due_hours", precision = 12, scale = 0)
  public Float getDueHours() {
    return this.dueHours;
  }

  public void setDueHours(Float dueHours) {
    this.dueHours = dueHours;
  }

  @Column(name = "mel_number")
  public String getMelNumber() {
    return this.melNumber;
  }

  public void setMelNumber(String melNumber) {
    this.melNumber = melNumber;
  }

  @Column(name = "rectification", length = 65535)
  public String getRectification() {
    return this.rectification;
  }

  public void setRectification(String rectification) {
    this.rectification = rectification;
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


