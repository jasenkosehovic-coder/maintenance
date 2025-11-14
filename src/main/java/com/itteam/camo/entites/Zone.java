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
@Table(name = "zone"
    , catalog = "camo_maintenance"
)
public class Zone implements java.io.Serializable {

  private int zoneId;
  private String name;
  private String description;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<TaskDefinition> taskDefinitions = new HashSet<TaskDefinition>(0);
  private Set<TaskZone> taskZones = new HashSet<TaskZone>(0);

  public Zone() {
  }

  @Id
  @Column(name = "zone_id", unique = true, nullable = false)
  public int getZoneId() {
    return this.zoneId;
  }

  public void setZoneId(int zoneId) {
    this.zoneId = zoneId;
  }

  @Column(name = "name")
  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "zone")
  public Set<TaskDefinition> getTaskDefinitions() {
    return this.taskDefinitions;
  }

  public void setTaskDefinitions(Set<TaskDefinition> taskDefinitions) {
    this.taskDefinitions = taskDefinitions;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "zone")
  public Set<TaskZone> getTaskZones() {
    return this.taskZones;
  }

  public void setTaskZones(Set<TaskZone> taskZones) {
    this.taskZones = taskZones;
  }

}


