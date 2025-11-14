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
@Table(name = "task_access_panel"
    , catalog = "camo_maintenance"
)
public class TaskAccessPanel implements java.io.Serializable {

  private int taskAccessPanelId;
  private AccessPanel accessPanel;
  private Make make;
  private Model model;
  private String taskNumber;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;

  public TaskAccessPanel() {
  }

  @Id
  @Column(name = "task_access_panel_id", unique = true, nullable = false)
  public int getTaskAccessPanelId() {
    return this.taskAccessPanelId;
  }

  public void setTaskAccessPanelId(int taskAccessPanelId) {
    this.taskAccessPanelId = taskAccessPanelId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "access_panel_id")
  public AccessPanel getAccessPanel() {
    return this.accessPanel;
  }

  public void setAccessPanel(AccessPanel accessPanel) {
    this.accessPanel = accessPanel;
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

  @Column(name = "task_number")
  public String getTaskNumber() {
    return this.taskNumber;
  }

  public void setTaskNumber(String taskNumber) {
    this.taskNumber = taskNumber;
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


