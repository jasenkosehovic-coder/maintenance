package com.itteam.camo.entities;

import static jakarta.persistence.GenerationType.IDENTITY;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "roles"
    , catalog = "camo_maintenance"
)
public class Roles implements java.io.Serializable {

  private Integer roleId;
  private String roleCode;
  private String roleDescription;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private Set<UserRoles> userRoleses = new HashSet<UserRoles>(0);
  private Set<UserAuthorizations> authorizations = new HashSet<UserAuthorizations>(0);

  public Roles() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "role_id", unique = true, nullable = false)
  public Integer getRoleId() {
    return this.roleId;
  }

  public void setRoleId(Integer roleId) {
    this.roleId = roleId;
  }

  @Column(name = "role_code", nullable = false)
  public String getRoleCode() {
    return this.roleCode;
  }

  public void setRoleCode(String roleCode) {
    this.roleCode = roleCode;
  }

  @Column(name = "role_description", length = 65535)
  public String getRoleDescription() {
    return this.roleDescription;
  }

  public void setRoleDescription(String roleDescription) {
    this.roleDescription = roleDescription;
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
  public boolean getActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "roles")
  public Set<UserRoles> getUserRoleses() {
    return this.userRoleses;
  }

  public void setUserRoleses(Set<UserRoles> userRoleses) {
    this.userRoleses = userRoleses;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "roles")
  public Set<UserAuthorizations> getAuthorizations() {
    return this.authorizations;
  }

  public void setAuthorizations(Set<UserAuthorizations> authorizations) {
    this.authorizations = authorizations;
  }

}


