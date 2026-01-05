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
  private String ammReference;
  private LocalDate manufactureDate;
  private String mpdReference;
  private Double mtowKg;
  private Integer totalCycles;
  private String totalHours;
  private LocalDate installDate;
  private Integer installCycles;
  private String installHours;
  private Integer cautionCycles;
  private String cautionHours;
  private LocalDate cautionDate;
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

  @Column(name = "aircraft_status", length = 20)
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

  @Column(name = "caution_days")
  public Integer getCautionDays() {
    return this.cautionDays;
  }

  public void setCautionDays(Integer cautionDays) {
    this.cautionDays = cautionDays;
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

  @Column(name = "caution_date", length = 10)
  public LocalDate getCautionDate() {
    return cautionDate;
  }

  public void setCautionDate(LocalDate cautionDate) {
    this.cautionDate = cautionDate;
  }

  @Column(name = "install_date", length = 10)
  public LocalDate getInstallDate() {
    return installDate;
  }

  public void setInstallDate(LocalDate installDate) {
    this.installDate = installDate;
  }

  @Column(name = "install_cycles")
  public Integer getInstallCycles() {
    return installCycles;
  }

  public void setInstallCycles(Integer installCycles) {
    this.installCycles = installCycles;
  }

  @Column(name = "install_hours", length = 20)
  public String getInstallHours() {
    return installHours;
  }

  public void setInstallHours(String installHours) {
    this.installHours = installHours;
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


