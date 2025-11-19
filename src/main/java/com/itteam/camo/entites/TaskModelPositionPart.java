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
@Table(name = "task_model_position_part"
    , catalog = "camo_maintenance"
)
public class TaskModelPositionPart implements java.io.Serializable {

  private int taskModelPositionPartId;
  private Make make;
  private Model model;
  private Part part;
  private Positions positions;
  private TaskDefinition taskDefinition;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;

  public TaskModelPositionPart() {
  }

  @Id
  @Column(name = "task_model_position_part_id", unique = true, nullable = false)
  public int getTaskModelPositionPartId() {
    return this.taskModelPositionPartId;
  }

  public void setTaskModelPositionPartId(int taskModelPositionPartId) {
    this.taskModelPositionPartId = taskModelPositionPartId;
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

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "part_id")
  public Part getPart() {
    return this.part;
  }

  public void setPart(Part part) {
    this.part = part;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "position_id")
  public Positions getPositions() {
    return this.positions;
  }

  public void setPositions(Positions positions) {
    this.positions = positions;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "task_id")
  public TaskDefinition getTaskDefinition() {
    return this.taskDefinition;
  }

  public void setTaskDefinition(TaskDefinition taskDefinition) {
    this.taskDefinition = taskDefinition;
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


