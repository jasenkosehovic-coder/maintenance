package com.itteam.camo.entites;

import static jakarta.persistence.GenerationType.IDENTITY;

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
@Table(name = "skill"
    , catalog = "camo_maintenance"
)
public class Skill implements java.io.Serializable {

  private Integer skillId;
  private String skillName;
  private String description;
  private Boolean active;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<DefectAircraft> defectAircrafts = new HashSet<DefectAircraft>(0);
  private Set<DefectComponent> defectComponents = new HashSet<DefectComponent>(0);
  private Set<TaskDefinition> taskDefinitions = new HashSet<TaskDefinition>(0);

  public Skill() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "skill_id", unique = true, nullable = false)
  public Integer getSkillId() {
    return this.skillId;
  }

  public void setSkillId(Integer skillId) {
    this.skillId = skillId;
  }

  @Column(name = "skill_name", nullable = false)
  public String getSkillName() {
    return this.skillName;
  }

  public void setSkillName(String skillName) {
    this.skillName = skillName;
  }

  @Column(name = "description", length = 65535)
  public String getDescription() {
    return this.description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  @Column(name = "active")
  public Boolean getActive() {
    return this.active;
  }

  public void setActive(Boolean active) {
    this.active = active;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "skill")
  public Set<DefectAircraft> getDefectAircrafts() {
    return this.defectAircrafts;
  }

  public void setDefectAircrafts(Set<DefectAircraft> defectAircrafts) {
    this.defectAircrafts = defectAircrafts;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "skill")
  public Set<DefectComponent> getDefectComponents() {
    return this.defectComponents;
  }

  public void setDefectComponents(Set<DefectComponent> defectComponents) {
    this.defectComponents = defectComponents;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "skill")
  public Set<TaskDefinition> getTaskDefinitions() {
    return this.taskDefinitions;
  }

  public void setTaskDefinitions(Set<TaskDefinition> taskDefinitions) {
    this.taskDefinitions = taskDefinitions;
  }

}


