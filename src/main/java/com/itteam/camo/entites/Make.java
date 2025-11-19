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
@Table(name = "make"
    , catalog = "camo_maintenance"
)
public class Make implements java.io.Serializable {

  private int makeId;
  private String makeName;
  private String makeDescription;
  private String veryonId;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<TaskModelApplicability> taskModelApplicabilities = new HashSet<TaskModelApplicability>(0);
  private Set<Aircraft> aircrafts = new HashSet<Aircraft>(0);
  private Set<TaskModelPosition> taskModelPositions = new HashSet<TaskModelPosition>(0);
  private Set<AccessPanel> accessPanels = new HashSet<AccessPanel>(0);
  private Set<Component> components = new HashSet<Component>(0);
  private Set<Model> models = new HashSet<Model>(0);
  private Set<Part> parts = new HashSet<Part>(0);
  private Set<TaskDefinition> taskDefinitions = new HashSet<TaskDefinition>(0);
  private Set<TaskModelPositionPart> taskModelPositionParts = new HashSet<TaskModelPositionPart>(0);
  private Set<TaskAccessPanel> taskAccessPanels = new HashSet<TaskAccessPanel>(0);

  public Make() {
  }

  @Id
  @Column(name = "make_id", unique = true, nullable = false)
  public int getMakeId() {
    return this.makeId;
  }

  public void setMakeId(int makeId) {
    this.makeId = makeId;
  }

  @Column(name = "make_name", nullable = false)
  public String getMakeName() {
    return this.makeName;
  }

  public void setMakeName(String makeName) {
    this.makeName = makeName;
  }

  @Column(name = "make_description", length = 65535)
  public String getMakeDescription() {
    return this.makeDescription;
  }

  public void setMakeDescription(String makeDescription) {
    this.makeDescription = makeDescription;
  }

  @Column(name = "veryon_id")
  public String getVeryonId() {
    return this.veryonId;
  }

  public void setVeryonId(String veryonId) {
    this.veryonId = veryonId;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<TaskModelApplicability> getTaskModelApplicabilities() {
    return this.taskModelApplicabilities;
  }

  public void setTaskModelApplicabilities(Set<TaskModelApplicability> taskModelApplicabilities) {
    this.taskModelApplicabilities = taskModelApplicabilities;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<Aircraft> getAircrafts() {
    return this.aircrafts;
  }

  public void setAircrafts(Set<Aircraft> aircrafts) {
    this.aircrafts = aircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<TaskModelPosition> getTaskModelPositions() {
    return this.taskModelPositions;
  }

  public void setTaskModelPositions(Set<TaskModelPosition> taskModelPositions) {
    this.taskModelPositions = taskModelPositions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<AccessPanel> getAccessPanels() {
    return this.accessPanels;
  }

  public void setAccessPanels(Set<AccessPanel> accessPanels) {
    this.accessPanels = accessPanels;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<Component> getComponents() {
    return this.components;
  }

  public void setComponents(Set<Component> components) {
    this.components = components;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<Model> getModels() {
    return this.models;
  }

  public void setModels(Set<Model> models) {
    this.models = models;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<Part> getParts() {
    return this.parts;
  }

  public void setParts(Set<Part> parts) {
    this.parts = parts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<TaskDefinition> getTaskDefinitions() {
    return this.taskDefinitions;
  }

  public void setTaskDefinitions(Set<TaskDefinition> taskDefinitions) {
    this.taskDefinitions = taskDefinitions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<TaskModelPositionPart> getTaskModelPositionParts() {
    return this.taskModelPositionParts;
  }

  public void setTaskModelPositionParts(Set<TaskModelPositionPart> taskModelPositionParts) {
    this.taskModelPositionParts = taskModelPositionParts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "make")
  public Set<TaskAccessPanel> getTaskAccessPanels() {
    return this.taskAccessPanels;
  }

  public void setTaskAccessPanels(Set<TaskAccessPanel> taskAccessPanels) {
    this.taskAccessPanels = taskAccessPanels;
  }

}


