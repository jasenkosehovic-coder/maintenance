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
@Table(name = "task_initialize_component"
    , catalog = "camo_maintenance"
)
public class TaskInitializeComponent implements java.io.Serializable {

  private int initTaskId;
  private Component component;
  private TaskDefinition taskDefinition;
  private Boolean isActive;
  private String note;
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

  public TaskInitializeComponent() {
  }

  @Id
  @Column(name = "init_task_id", unique = true, nullable = false)
  public int getInitTaskId() {
    return this.initTaskId;
  }

  public void setInitTaskId(int initTaskId) {
    this.initTaskId = initTaskId;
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
  @JoinColumn(name = "task_id")
  public TaskDefinition getTaskDefinition() {
    return this.taskDefinition;
  }

  public void setTaskDefinition(TaskDefinition taskDefinition) {
    this.taskDefinition = taskDefinition;
  }

  @Column(name = "is_active")
  public Boolean getIsActive() {
    return this.isActive;
  }

  public void setIsActive(Boolean isActive) {
    this.isActive = isActive;
  }

  @Column(name = "note", length = 65535)
  public String getNote() {
    return this.note;
  }

  public void setNote(String note) {
    this.note = note;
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


