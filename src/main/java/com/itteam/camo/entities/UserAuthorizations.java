package com.itteam.camo.entities;

import static jakarta.persistence.GenerationType.IDENTITY;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_authorizations"
    , catalog = "camo_maintenance"
)
public class UserAuthorizations implements java.io.Serializable {

  private Integer authorizationId;
  private Roles roles;
  private String authorizationCode;
  private String authorizationDescription;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private boolean active;

  public UserAuthorizations() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "authorization_id", unique = true, nullable = false)
  public Integer getAuthorizationId() {
    return this.authorizationId;
  }

  public void setAuthorizationId(Integer authorizationId) {
    this.authorizationId = authorizationId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "role_id", nullable = false)
  public Roles getRoles() {
    return this.roles;
  }

  public void setRoles(Roles roles) {
    this.roles = roles;
  }

  @Column(name = "authorization_code", nullable = false)
  public String getAuthorizationCode() {
    return this.authorizationCode;
  }

  public void setAuthorizationCode(String authorizationCode) {
    this.authorizationCode = authorizationCode;
  }

  @Column(name = "authorization_description", length = 65535)
  public String getAuthorizationDescription() {
    return this.authorizationDescription;
  }

  public void setAuthorizationDescription(String authorizationDescription) {
    this.authorizationDescription = authorizationDescription;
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

}
