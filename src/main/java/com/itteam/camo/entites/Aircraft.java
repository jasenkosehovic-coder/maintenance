package com.itteam.camo.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "aircraft"
    , catalog = "camo_maintenance"
)
public class Aircraft implements java.io.Serializable {

  private Integer aircraftId;
  private Companies companies;
  private String makeName;
  private String modelName;
  private String registration;
  private String serial;
  private String aircraftStatus;
  private String ampReference;
  private LocalDate manufactureDate;
  private Double mtowKg;
  private Integer totalCycles;
  private String totalHours;
  private LocalDate phaseInDate;
  private Integer phaseInCycles;
  private String phaseInHours;
  private Integer dsgCycles;
  private String dsgHours;
  private Integer cautionCycles;
  private String cautionHours;
  private Integer cautionDays;
  private String sysCreatedBy;
  @CreatedDate
  @Column(name = "sys_created_date", nullable = false, updatable = false, length = 26)
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  @LastModifiedDate
  @Column(name = "sys_modified_date", length = 26)
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private Set<TaskInitializeAircraft> taskInitializeAircrafts = new HashSet<TaskInitializeAircraft>(0);
  private Set<UserAircrafts> userAircraftses = new HashSet<UserAircrafts>(0);
  private Set<DefectAircraft> defectAircrafts = new HashSet<DefectAircraft>(0);
  private Set<Component> components = new HashSet<Component>(0);

  public Aircraft() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "aircraft_id", unique = true, nullable = false)
  public Integer getAircraftId() {
    return this.aircraftId;
  }

  public void setAircraftId(Integer aircraftId) {
    this.aircraftId = aircraftId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "company_id")
  public Companies getCompanies() {
    return this.companies;
  }

  public void setCompanies(Companies companies) {
    this.companies = companies;
  }

  @Column(name = "make_name", nullable = false, length = 50)
  public String getMakeName() {
    return this.makeName;
  }

  public void setMakeName(String makeName) {
    this.makeName = makeName;
  }

  @Column(name = "model_name", nullable = false, length = 50)
  public String getModelName() {
    return this.modelName;
  }

  public void setModelName(String modelName) {
    this.modelName = modelName;
  }

  @Column(name = "registration", nullable = false, length = 50)
  public String getRegistration() {
    return this.registration;
  }

  public void setRegistration(String registration) {
    this.registration = registration;
  }

  @Column(name = "serial", nullable = false, length = 50)
  public String getSerial() {
    return this.serial;
  }

  public void setSerial(String serial) {
    this.serial = serial;
  }

  @Column(name = "status", length = 20)
  public String getAircraftStatus() {
    return this.aircraftStatus;
  }

  public void setAircraftStatus(String aircraftStatus) {
    this.aircraftStatus = aircraftStatus;
  }

  @Column(name = "amp_reference")
  public String getAmpReference() {
    return this.ampReference;
  }

  public void setAmpReference(String ampReference) {
    this.ampReference = ampReference;
  }

  @Column(name = "manufacture_date", length = 10)
  public LocalDate getManufactureDate() {
    return this.manufactureDate;
  }

  public void setManufactureDate(LocalDate manufactureDate) {
    this.manufactureDate = manufactureDate;
  }

  @Column(name = "mtow_kg", columnDefinition = "DECIMAL(22,2)")
  public Double getMtowKg() {
    return this.mtowKg;
  }

  public void setMtowKg(Double mtowKg) {
    this.mtowKg = mtowKg;
  }

  @Column(name = "total_cycles")
  public Integer getTotalCycles() {
    return this.totalCycles;
  }

  public void setTotalCycles(Integer totalCycles) {
    this.totalCycles = totalCycles;
  }

  @Column(name = "total_hours", length = 20)
  public String getTotalHours() {
    return this.totalHours;
  }

  public void setTotalHours(String totalHours) {
    this.totalHours = totalHours;
  }

  @Column(name = "caution_cycles")
  public Integer getCautionCycles() {
    return this.cautionCycles;
  }

  public void setCautionCycles(Integer cautionCycles) {
    this.cautionCycles = cautionCycles;
  }

  @Column(name = "caution_hours", length = 20)
  public String getCautionHours() {
    return this.cautionHours;
  }

  public void setCautionHours(String cautionHours) {
    this.cautionHours = cautionHours;
  }

  @Column(name = "sys_created_by")
  public String getSysCreatedBy() {
    return this.sysCreatedBy;
  }

  public void setSysCreatedBy(String sysCreatedBy) {
    this.sysCreatedBy = sysCreatedBy;
  }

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

  public LocalDateTime getSysModifiedDate() {
    return this.sysModifiedDate;
  }

  public void setSysModifiedDate(LocalDateTime sysModifiedDate) {
    this.sysModifiedDate = sysModifiedDate;
  }

  @Column(name = "active", columnDefinition = "TINYINT(1) DEFAULT 1")
  public boolean isActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @Column(name = "caution_days")
  public Integer getCautionDays() {
    return cautionDays;
  }

  public void setCautionDays(Integer cautionDays) {
    this.cautionDays = cautionDays;
  }

  @Column(name = "phase_in_date", length = 10)
  public LocalDate getPhaseInDate() {
    return phaseInDate;
  }

  public void setPhaseInDate(LocalDate phaseInDate) {
    this.phaseInDate = phaseInDate;
  }

  @Column(name = "phase_in_cycles")
  public Integer getPhaseInCycles() {
    return phaseInCycles;
  }

  public void setPhaseInCycles(Integer phaseInCycles) {
    this.phaseInCycles = phaseInCycles;
  }

  @Column(name = "phase_in_hours", length = 20)
  public String getPhaseInHours() {
    return phaseInHours;
  }

  public void setPhaseInHours(String phaseInHours) {
    this.phaseInHours = phaseInHours;
  }

  @Column(name = "dsg_cycles")
  public Integer getDsgCycles() {
    return dsgCycles;
  }

  public void setDsgCycles(Integer dsgCycles) {
    this.dsgCycles = dsgCycles;
  }

  @Column(name = "dsg_hours", length = 20)
  public String getDsgHours() {
    return dsgHours;
  }

  public void setDsgHours(String dsgHours) {
    this.dsgHours = dsgHours;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "aircraft")
  public Set<TaskInitializeAircraft> getTaskInitializeAircrafts() {
    return this.taskInitializeAircrafts;
  }

  public void setTaskInitializeAircrafts(Set<TaskInitializeAircraft> taskInitializeAircrafts) {
    this.taskInitializeAircrafts = taskInitializeAircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "aircraft")
  public Set<UserAircrafts> getUserAircraftses() {
    return this.userAircraftses;
  }

  public void setUserAircraftses(Set<UserAircrafts> userAircraftses) {
    this.userAircraftses = userAircraftses;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "aircraft")
  public Set<DefectAircraft> getDefectAircrafts() {
    return this.defectAircrafts;
  }

  public void setDefectAircrafts(Set<DefectAircraft> defectAircrafts) {
    this.defectAircrafts = defectAircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "aircraft")
  public Set<Component> getComponents() {
    return this.components;
  }

  public void setComponents(Set<Component> components) {
    this.components = components;
  }

}


