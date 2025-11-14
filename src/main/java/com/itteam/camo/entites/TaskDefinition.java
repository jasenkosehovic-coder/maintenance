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
@Table(name = "task_definition"
    , catalog = "camo_maintenance"
)
public class TaskDefinition implements java.io.Serializable {

  private int taskId;
  private CriticalInspection criticalInspection;
  private Make make;
  private Model model;
  private Section section;
  private Skill skill;
  private TaskTypes taskTypes;
  private Zone zone;
  private String taskNumber;
  private String title;
  private String description;
  private String companyText;
  private String componentAction;
  private String effectivity;
  private String source;
  private String intervalType;
  private String ata;
  private Boolean cdccl;
  private Boolean ewis;
  private Float taskHours;
  private String actionTaken;
  private Integer intervalCycles;
  private String intervalDate;
  private Integer intervalHours;
  private Integer thresholdCycles;
  private String thresholdDate;
  private Integer thresholdDays;
  private Integer thresholdHours;
  private Integer toleranceCycles;
  private String toleranceDate;
  private Integer toleranceHours;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<TaskModelPositionPart> taskModelPositionParts = new HashSet<TaskModelPositionPart>(0);
  private Set<TaskInitializeAircraft> taskInitializeAircrafts = new HashSet<TaskInitializeAircraft>(0);
  private Set<TaskInitializeComponent> taskInitializeComponents = new HashSet<TaskInitializeComponent>(0);
  private Set<TaskModelApplicability> taskModelApplicabilities = new HashSet<TaskModelApplicability>(0);
  private Set<TaskReference> taskReferences = new HashSet<TaskReference>(0);
  private Set<TaskModelPosition> taskModelPositions = new HashSet<TaskModelPosition>(0);
  private Set<TaskPartApplicability> taskPartApplicabilities = new HashSet<TaskPartApplicability>(0);
  private Set<TaskZone> taskZones = new HashSet<TaskZone>(0);
  private Set<TaskPartPosition> taskPartPositions = new HashSet<TaskPartPosition>(0);

  public TaskDefinition() {
  }

  @Id
  @Column(name = "task_id", unique = true, nullable = false)
  public int getTaskId() {
    return this.taskId;
  }

  public void setTaskId(int taskId) {
    this.taskId = taskId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "critical_inspection_id")
  public CriticalInspection getCriticalInspection() {
    return this.criticalInspection;
  }

  public void setCriticalInspection(CriticalInspection criticalInspection) {
    this.criticalInspection = criticalInspection;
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
  @JoinColumn(name = "section_id")
  public Section getSection() {
    return this.section;
  }

  public void setSection(Section section) {
    this.section = section;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "skill_id")
  public Skill getSkill() {
    return this.skill;
  }

  public void setSkill(Skill skill) {
    this.skill = skill;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "task_type_id")
  public TaskTypes getTaskTypes() {
    return this.taskTypes;
  }

  public void setTaskTypes(TaskTypes taskTypes) {
    this.taskTypes = taskTypes;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "zone_id")
  public Zone getZone() {
    return this.zone;
  }

  public void setZone(Zone zone) {
    this.zone = zone;
  }

  @Column(name = "task_number")
  public String getTaskNumber() {
    return this.taskNumber;
  }

  public void setTaskNumber(String taskNumber) {
    this.taskNumber = taskNumber;
  }

  @Column(name = "title")
  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  @Column(name = "description", length = 65535)
  public String getDescription() {
    return this.description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  @Column(name = "company_text", length = 65535)
  public String getCompanyText() {
    return this.companyText;
  }

  public void setCompanyText(String companyText) {
    this.companyText = companyText;
  }

  @Column(name = "component_action")
  public String getComponentAction() {
    return this.componentAction;
  }

  public void setComponentAction(String componentAction) {
    this.componentAction = componentAction;
  }

  @Column(name = "effectivity")
  public String getEffectivity() {
    return this.effectivity;
  }

  public void setEffectivity(String effectivity) {
    this.effectivity = effectivity;
  }

  @Column(name = "source")
  public String getSource() {
    return this.source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  @Column(name = "interval_type")
  public String getIntervalType() {
    return this.intervalType;
  }

  public void setIntervalType(String intervalType) {
    this.intervalType = intervalType;
  }

  @Column(name = "ata")
  public String getAta() {
    return this.ata;
  }

  public void setAta(String ata) {
    this.ata = ata;
  }

  @Column(name = "cdccl")
  public Boolean getCdccl() {
    return this.cdccl;
  }

  public void setCdccl(Boolean cdccl) {
    this.cdccl = cdccl;
  }

  @Column(name = "ewis")
  public Boolean getEwis() {
    return this.ewis;
  }

  public void setEwis(Boolean ewis) {
    this.ewis = ewis;
  }

  @Column(name = "task_hours", precision = 12, scale = 0)
  public Float getTaskHours() {
    return this.taskHours;
  }

  public void setTaskHours(Float taskHours) {
    this.taskHours = taskHours;
  }

  @Column(name = "action_taken", length = 65535)
  public String getActionTaken() {
    return this.actionTaken;
  }

  public void setActionTaken(String actionTaken) {
    this.actionTaken = actionTaken;
  }

  @Column(name = "interval_cycles")
  public Integer getIntervalCycles() {
    return this.intervalCycles;
  }

  public void setIntervalCycles(Integer intervalCycles) {
    this.intervalCycles = intervalCycles;
  }

  @Column(name = "interval_date")
  public String getIntervalDate() {
    return this.intervalDate;
  }

  public void setIntervalDate(String intervalDate) {
    this.intervalDate = intervalDate;
  }

  @Column(name = "interval_hours")
  public Integer getIntervalHours() {
    return this.intervalHours;
  }

  public void setIntervalHours(Integer intervalHours) {
    this.intervalHours = intervalHours;
  }

  @Column(name = "threshold_cycles")
  public Integer getThresholdCycles() {
    return this.thresholdCycles;
  }

  public void setThresholdCycles(Integer thresholdCycles) {
    this.thresholdCycles = thresholdCycles;
  }

  @Column(name = "threshold_date")
  public String getThresholdDate() {
    return this.thresholdDate;
  }

  public void setThresholdDate(String thresholdDate) {
    this.thresholdDate = thresholdDate;
  }

  @Column(name = "threshold_days")
  public Integer getThresholdDays() {
    return this.thresholdDays;
  }

  public void setThresholdDays(Integer thresholdDays) {
    this.thresholdDays = thresholdDays;
  }

  @Column(name = "threshold_hours")
  public Integer getThresholdHours() {
    return this.thresholdHours;
  }

  public void setThresholdHours(Integer thresholdHours) {
    this.thresholdHours = thresholdHours;
  }

  @Column(name = "tolerance_cycles")
  public Integer getToleranceCycles() {
    return this.toleranceCycles;
  }

  public void setToleranceCycles(Integer toleranceCycles) {
    this.toleranceCycles = toleranceCycles;
  }

  @Column(name = "tolerance_date")
  public String getToleranceDate() {
    return this.toleranceDate;
  }

  public void setToleranceDate(String toleranceDate) {
    this.toleranceDate = toleranceDate;
  }

  @Column(name = "tolerance_hours")
  public Integer getToleranceHours() {
    return this.toleranceHours;
  }

  public void setToleranceHours(Integer toleranceHours) {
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskModelPositionPart> getTaskModelPositionParts() {
    return this.taskModelPositionParts;
  }

  public void setTaskModelPositionParts(Set<TaskModelPositionPart> taskModelPositionParts) {
    this.taskModelPositionParts = taskModelPositionParts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskInitializeAircraft> getTaskInitializeAircrafts() {
    return this.taskInitializeAircrafts;
  }

  public void setTaskInitializeAircrafts(Set<TaskInitializeAircraft> taskInitializeAircrafts) {
    this.taskInitializeAircrafts = taskInitializeAircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskInitializeComponent> getTaskInitializeComponents() {
    return this.taskInitializeComponents;
  }

  public void setTaskInitializeComponents(Set<TaskInitializeComponent> taskInitializeComponents) {
    this.taskInitializeComponents = taskInitializeComponents;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskModelApplicability> getTaskModelApplicabilities() {
    return this.taskModelApplicabilities;
  }

  public void setTaskModelApplicabilities(Set<TaskModelApplicability> taskModelApplicabilities) {
    this.taskModelApplicabilities = taskModelApplicabilities;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskReference> getTaskReferences() {
    return this.taskReferences;
  }

  public void setTaskReferences(Set<TaskReference> taskReferences) {
    this.taskReferences = taskReferences;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskModelPosition> getTaskModelPositions() {
    return this.taskModelPositions;
  }

  public void setTaskModelPositions(Set<TaskModelPosition> taskModelPositions) {
    this.taskModelPositions = taskModelPositions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskPartApplicability> getTaskPartApplicabilities() {
    return this.taskPartApplicabilities;
  }

  public void setTaskPartApplicabilities(Set<TaskPartApplicability> taskPartApplicabilities) {
    this.taskPartApplicabilities = taskPartApplicabilities;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskZone> getTaskZones() {
    return this.taskZones;
  }

  public void setTaskZones(Set<TaskZone> taskZones) {
    this.taskZones = taskZones;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "taskDefinition")
  public Set<TaskPartPosition> getTaskPartPositions() {
    return this.taskPartPositions;
  }

  public void setTaskPartPositions(Set<TaskPartPosition> taskPartPositions) {
    this.taskPartPositions = taskPartPositions;
  }

}


