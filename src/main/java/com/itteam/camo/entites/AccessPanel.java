package com.itteam.camo.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "access_panel"
    , catalog = "camo_maintenance"
)
public class AccessPanel implements java.io.Serializable {

  private int accessPanelId;
  private Make make;
  private Model model;
  private Float manHours;
  private String description;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<TaskAccessPanel> taskAccessPanels = new HashSet<TaskAccessPanel>(0);

  public AccessPanel() {
  }

  @Id
  @Column(name = "access_panel_id", unique = true, nullable = false)
  public int getAccessPanelId() {
    return this.accessPanelId;
  }

  public void setAccessPanelId(int accessPanelId) {
    this.accessPanelId = accessPanelId;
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

  @Column(name = "man_hours", precision = 12, scale = 0)
  public Float getManHours() {
    return this.manHours;
  }

  public void setManHours(Float manHours) {
    this.manHours = manHours;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "accessPanel")
  public Set<TaskAccessPanel> getTaskAccessPanels() {
    return this.taskAccessPanels;
  }

  public void setTaskAccessPanels(Set<TaskAccessPanel> taskAccessPanels) {
    this.taskAccessPanels = taskAccessPanels;
  }

}


