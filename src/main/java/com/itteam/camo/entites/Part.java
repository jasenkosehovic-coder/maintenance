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
@Table(name = "part"
    , catalog = "camo_maintenance"
)
public class Part implements java.io.Serializable {

  private int partId;
  private Make make;
  private Model model;
  private String partNumber;
  private String partDescription;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<Component> componentsForPartId = new HashSet<Component>(0);
  private Set<TaskPartPosition> taskPartPositions = new HashSet<TaskPartPosition>(0);
  private Set<Component> componentsForParentPartId = new HashSet<Component>(0);
  private Set<TaskPartApplicability> taskPartApplicabilities = new HashSet<TaskPartApplicability>(0);
  private Set<TaskModelPositionPart> taskModelPositionParts = new HashSet<TaskModelPositionPart>(0);

  public Part() {
  }

  @Id
  @Column(name = "part_id", unique = true, nullable = false)
  public int getPartId() {
    return this.partId;
  }

  public void setPartId(int partId) {
    this.partId = partId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "make_id")
  public Make getMake() {
    return this.make;
  }

  public void setMake(Make make) {
    this.make = make;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "model_id")
  public Model getModel() {
    return this.model;
  }

  public void setModel(Model model) {
    this.model = model;
  }

  @Column(name = "part_number")
  public String getPartNumber() {
    return this.partNumber;
  }

  public void setPartNumber(String partNumber) {
    this.partNumber = partNumber;
  }

  @Column(name = "part_description", length = 65535)
  public String getPartDescription() {
    return this.partDescription;
  }

  public void setPartDescription(String partDescription) {
    this.partDescription = partDescription;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "partByPartId")
  public Set<Component> getComponentsForPartId() {
    return this.componentsForPartId;
  }

  public void setComponentsForPartId(Set<Component> componentsForPartId) {
    this.componentsForPartId = componentsForPartId;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "part")
  public Set<TaskPartPosition> getTaskPartPositions() {
    return this.taskPartPositions;
  }

  public void setTaskPartPositions(Set<TaskPartPosition> taskPartPositions) {
    this.taskPartPositions = taskPartPositions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "partByParentPartId")
  public Set<Component> getComponentsForParentPartId() {
    return this.componentsForParentPartId;
  }

  public void setComponentsForParentPartId(Set<Component> componentsForParentPartId) {
    this.componentsForParentPartId = componentsForParentPartId;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "part")
  public Set<TaskPartApplicability> getTaskPartApplicabilities() {
    return this.taskPartApplicabilities;
  }

  public void setTaskPartApplicabilities(Set<TaskPartApplicability> taskPartApplicabilities) {
    this.taskPartApplicabilities = taskPartApplicabilities;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "part")
  public Set<TaskModelPositionPart> getTaskModelPositionParts() {
    return this.taskModelPositionParts;
  }

  public void setTaskModelPositionParts(Set<TaskModelPositionPart> taskModelPositionParts) {
    this.taskModelPositionParts = taskModelPositionParts;
  }

}


