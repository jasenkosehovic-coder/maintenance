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
@Table(name = "user_aircrafts"
    , catalog = "camo_maintenance"
    , uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "aircraft_id"})
)
public class UserAircrafts implements java.io.Serializable {

  private int userAircraftId;
  private Aircraft aircraft;
  private Users users;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;

  public UserAircrafts() {
  }

  @Id
  @Column(name = "user_aircraft_id", unique = true, nullable = false)
  public int getUserAircraftId() {
    return this.userAircraftId;
  }

  public void setUserAircraftId(int userAircraftId) {
    this.userAircraftId = userAircraftId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "aircraft_id", nullable = false)
  public Aircraft getAircraft() {
    return this.aircraft;
  }

  public void setAircraft(Aircraft aircraft) {
    this.aircraft = aircraft;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  public Users getUsers() {
    return this.users;
  }

  public void setUsers(Users users) {
    this.users = users;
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

  @Column(name = "active", nullable = false)
  public boolean isActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

}


