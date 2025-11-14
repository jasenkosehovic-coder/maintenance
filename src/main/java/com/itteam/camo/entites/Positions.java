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
@Table(name = "positions"
    , catalog = "camo_maintenance"
)
public class Positions implements java.io.Serializable {

  private int positionId;
  private String positionName;
  private String ata;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<TaskModelPositionPart> taskModelPositionParts = new HashSet<TaskModelPositionPart>(0);
  private Set<Component> components = new HashSet<Component>(0);
  private Set<TaskPartPosition> taskPartPositions = new HashSet<TaskPartPosition>(0);
  private Set<TaskModelPosition> taskModelPositions = new HashSet<TaskModelPosition>(0);

  public Positions() {
  }

  @Id
  @Column(name = "position_id", unique = true, nullable = false)
  public int getPositionId() {
    return this.positionId;
  }

  public void setPositionId(int positionId) {
    this.positionId = positionId;
  }

  @Column(name = "position_name")
  public String getPositionName() {
    return this.positionName;
  }

  public void setPositionName(String positionName) {
    this.positionName = positionName;
  }

  @Column(name = "ata")
  public String getAta() {
    return this.ata;
  }

  public void setAta(String ata) {
    this.ata = ata;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "positions")
  public Set<TaskModelPositionPart> getTaskModelPositionParts() {
    return this.taskModelPositionParts;
  }

  public void setTaskModelPositionParts(Set<TaskModelPositionPart> taskModelPositionParts) {
    this.taskModelPositionParts = taskModelPositionParts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "positions")
  public Set<Component> getComponents() {
    return this.components;
  }

  public void setComponents(Set<Component> components) {
    this.components = components;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "positions")
  public Set<TaskPartPosition> getTaskPartPositions() {
    return this.taskPartPositions;
  }

  public void setTaskPartPositions(Set<TaskPartPosition> taskPartPositions) {
    this.taskPartPositions = taskPartPositions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "positions")
  public Set<TaskModelPosition> getTaskModelPositions() {
    return this.taskModelPositions;
  }

  public void setTaskModelPositions(Set<TaskModelPosition> taskModelPositions) {
    this.taskModelPositions = taskModelPositions;
  }

}


