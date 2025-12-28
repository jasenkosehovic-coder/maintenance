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
@Table(name = "aircraft"
    , catalog = "camo_maintenance"
)
public class Aircraft implements java.io.Serializable {

  private int aircraftId;
  private Companies companies;
  private Make make;
  private Model model;
  private String registration;
  private String serial;
  private String aircraftStatus;
  private String ammReference;
  private LocalDate manufactureDate;
  private String mpdReference;
  private Double mtowKg;
  private Integer totalCycles;
  private Double totalHours;
  private Integer cautionCycles;
  private Integer cautionDays;
  private Double cautionHours;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private Set<TaskInitializeAircraft> taskInitializeAircrafts = new HashSet<TaskInitializeAircraft>(0);
  private Set<UserAircrafts> userAircraftses = new HashSet<UserAircrafts>(0);
  private Set<DefectAircraft> defectAircrafts = new HashSet<DefectAircraft>(0);
  private Set<Component> components = new HashSet<Component>(0);

  public Aircraft() {
  }

  @Id
  @Column(name = "aircraft_id", unique = true, nullable = false)
  public int getAircraftId() {
    return this.aircraftId;
  }

  public void setAircraftId(int aircraftId) {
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

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "make_id", nullable = false)
  public Make getMake() {
    return this.make;
  }

  public void setMake(Make make) {
    this.make = make;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "model_id", nullable = false)
  public Model getModel() {
    return this.model;
  }

  public void setModel(Model model) {
    this.model = model;
  }

  @Column(name = "registration")
  public String getRegistration() {
    return this.registration;
  }

  public void setRegistration(String registration) {
    this.registration = registration;
  }

  @Column(name = "serial")
  public String getSerial() {
    return this.serial;
  }

  public void setSerial(String serial) {
    this.serial = serial;
  }

  @Column(name = "aircraft_status")
  public String getAircraftStatus() {
    return this.aircraftStatus;
  }

  public void setAircraftStatus(String aircraftStatus) {
    this.aircraftStatus = aircraftStatus;
  }

  @Column(name = "amm_reference")
  public String getAmmReference() {
    return this.ammReference;
  }

  public void setAmmReference(String ammReference) {
    this.ammReference = ammReference;
  }

  @Column(name = "manufacture_date", length = 10)
  public LocalDate getManufactureDate() {
    return this.manufactureDate;
  }

  public void setManufactureDate(LocalDate manufactureDate) {
    this.manufactureDate = manufactureDate;
  }

  @Column(name = "mpd_reference")
  public String getMpdReference() {
    return this.mpdReference;
  }

  public void setMpdReference(String mpdReference) {
    this.mpdReference = mpdReference;
  }

  @Column(name = "mtow_kg", precision = 22, scale = 0)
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

  @Column(name = "total_hours", precision = 22, scale = 0)
  public Double getTotalHours() {
    return this.totalHours;
  }

  public void setTotalHours(Double totalHours) {
    this.totalHours = totalHours;
  }

  @Column(name = "caution_cycles")
  public Integer getCautionCycles() {
    return this.cautionCycles;
  }

  public void setCautionCycles(Integer cautionCycles) {
    this.cautionCycles = cautionCycles;
  }

  @Column(name = "caution_days")
  public Integer getCautionDays() {
    return this.cautionDays;
  }

  public void setCautionDays(Integer cautionDays) {
    this.cautionDays = cautionDays;
  }

  @Column(name = "caution_hours", precision = 22, scale = 0)
  public Double getCautionHours() {
    return this.cautionHours;
  }

  public void setCautionHours(Double cautionHours) {
    this.cautionHours = cautionHours;
  }

  @Column(name = "sys_created_by")
  public String getSysCreatedBy() {
    return this.sysCreatedBy;
  }

  public void setSysCreatedBy(String sysCreatedBy) {
    this.sysCreatedBy = sysCreatedBy;
  }

  @Column(name = "sys_created_date", length = 26)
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

  @Column(name = "sys_modified_date", length = 26)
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


