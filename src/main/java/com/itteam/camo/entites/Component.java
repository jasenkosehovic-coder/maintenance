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
@Table(name = "component"
    , catalog = "camo_maintenance"
)
public class Component implements java.io.Serializable {

  private int componentId;
  private Aircraft aircraft;
  private Make make;
  private Model model;
  private Part partByPartId;
  private Part partByParentPartId;
  private Positions positions;
  private String serial;
  private String parentSerial;
  private LocalDate manufacturingDate;
  private String note;
  private Integer totalCycles;
  private Float totalHours;
  private Integer installCycles;
  private LocalDate installDate;
  private Float installHours;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<DefectComponent> defectComponents = new HashSet<DefectComponent>(0);
  private Set<ParagraphInformationComp> paragraphInformationComps = new HashSet<ParagraphInformationComp>(0);
  private Set<TaskInitializeComponent> taskInitializeComponents = new HashSet<TaskInitializeComponent>(0);

  public Component() {
  }

  @Id
  @Column(name = "component_id", unique = true, nullable = false)
  public int getComponentId() {
    return this.componentId;
  }

  public void setComponentId(int componentId) {
    this.componentId = componentId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "aircraft_id")
  public Aircraft getAircraft() {
    return this.aircraft;
  }

  public void setAircraft(Aircraft aircraft) {
    this.aircraft = aircraft;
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
  public Part getPartByPartId() {
    return this.partByPartId;
  }

  public void setPartByPartId(Part partByPartId) {
    this.partByPartId = partByPartId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_part_id")
  public Part getPartByParentPartId() {
    return this.partByParentPartId;
  }

  public void setPartByParentPartId(Part partByParentPartId) {
    this.partByParentPartId = partByParentPartId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "position_id")
  public Positions getPositions() {
    return this.positions;
  }

  public void setPositions(Positions positions) {
    this.positions = positions;
  }

  @Column(name = "serial")
  public String getSerial() {
    return this.serial;
  }

  public void setSerial(String serial) {
    this.serial = serial;
  }

  @Column(name = "parent_serial")
  public String getParentSerial() {
    return this.parentSerial;
  }

  public void setParentSerial(String parentSerial) {
    this.parentSerial = parentSerial;
  }

  @Column(name = "manufacturing_date", length = 10)
  public LocalDate getManufacturingDate() {
    return this.manufacturingDate;
  }

  public void setManufacturingDate(LocalDate manufacturingDate) {
    this.manufacturingDate = manufacturingDate;
  }

  @Column(name = "note", length = 65535)
  public String getNote() {
    return this.note;
  }

  public void setNote(String note) {
    this.note = note;
  }

  @Column(name = "total_cycles")
  public Integer getTotalCycles() {
    return this.totalCycles;
  }

  public void setTotalCycles(Integer totalCycles) {
    this.totalCycles = totalCycles;
  }

  @Column(name = "total_hours", precision = 12, scale = 0)
  public Float getTotalHours() {
    return this.totalHours;
  }

  public void setTotalHours(Float totalHours) {
    this.totalHours = totalHours;
  }

  @Column(name = "install_cycles")
  public Integer getInstallCycles() {
    return this.installCycles;
  }

  public void setInstallCycles(Integer installCycles) {
    this.installCycles = installCycles;
  }

  @Column(name = "install_date", length = 10)
  public LocalDate getInstallDate() {
    return this.installDate;
  }

  public void setInstallDate(LocalDate installDate) {
    this.installDate = installDate;
  }

  @Column(name = "install_hours", precision = 12, scale = 0)
  public Float getInstallHours() {
    return this.installHours;
  }

  public void setInstallHours(Float installHours) {
    this.installHours = installHours;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
  public Set<DefectComponent> getDefectComponents() {
    return this.defectComponents;
  }

  public void setDefectComponents(Set<DefectComponent> defectComponents) {
    this.defectComponents = defectComponents;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
  public Set<ParagraphInformationComp> getParagraphInformationComps() {
    return this.paragraphInformationComps;
  }

  public void setParagraphInformationComps(Set<ParagraphInformationComp> paragraphInformationComps) {
    this.paragraphInformationComps = paragraphInformationComps;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
  public Set<TaskInitializeComponent> getTaskInitializeComponents() {
    return this.taskInitializeComponents;
  }

  public void setTaskInitializeComponents(Set<TaskInitializeComponent> taskInitializeComponents) {
    this.taskInitializeComponents = taskInitializeComponents;
  }

}


