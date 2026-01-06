package com.itteam.camo.entites;

import static jakarta.persistence.GenerationType.IDENTITY;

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

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users"
    , catalog = "camo_maintenance"
    , uniqueConstraints = @UniqueConstraint(columnNames = "user_name")
)
public class Users implements java.io.Serializable {

  private Integer userId;
  private Companies companies;
  private String userName;
  private String password;
  private String firstName;
  private String lastName;
  private String oib;
  private String mail;
  private byte[] picture;
  private String pictureType;
  private String sysCreatedBy;
  @CreatedDate
  @Column(name = "sys_created_date", nullable = false, updatable = false, length = 26)
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  @LastModifiedDate
  @Column(name = "sys_modified_date", length = 26)
  private LocalDateTime sysModifiedDate;
  private boolean active;
  private LocalDateTime lastLogin;
  private String refreshToken;
  private Set<UserAircrafts> userAircraftses = new HashSet<>(0);
  private Set<UserRoles> userRoleses = new HashSet<>(0);
  private LocalDate licenceActiveUntil;

  public Users() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "user_id", unique = true, nullable = false)
  public Integer getUserId() {
    return this.userId;
  }

  public void setUserId(Integer userId) {
    this.userId = userId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "company_id")
  public Companies getCompanies() {
    return this.companies;
  }

  public void setCompanies(Companies companies) {
    this.companies = companies;
  }

  @Column(name = "user_name", unique = true, nullable = false)
  public String getUserName() {
    return this.userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  @Column(name = "password", nullable = false)
  public String getPassword() {
    return this.password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  @Column(name = "first_name", length = 100)
  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  @Column(name = "last_name", length = 100)
  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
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
  public boolean getActive() {
    return this.active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @Column(name = "last_login", length = 26)
  public LocalDateTime getLastLogin() {
    return this.lastLogin;
  }

  public void setLastLogin(LocalDateTime lastLogin) {
    this.lastLogin = lastLogin;
  }

  @Column(name = "refresh_token")
  public String getRefreshToken() {
    return this.refreshToken;
  }

  public void setRefreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "users")
  public Set<UserAircrafts> getUserAircraftses() {
    return this.userAircraftses;
  }

  public void setUserAircraftses(Set<UserAircrafts> userAircraftses) {
    this.userAircraftses = userAircraftses;
  }

  @OneToMany(fetch = FetchType.EAGER, mappedBy = "users")
  public Set<UserRoles> getUserRoleses() {
    return this.userRoleses;
  }

  public void setUserRoleses(Set<UserRoles> userRoleses) {
    this.userRoleses = userRoleses;
  }

  @Column(name = "licence_active_until", length = 26)
  public LocalDate getLicenceActiveUntil() {
    return this.licenceActiveUntil;
  }

  public void setLicenceActiveUntil(LocalDate licenceActiveUntil) {
    this.licenceActiveUntil = licenceActiveUntil;
  }

  @Column(name = "oib", length = 13)
  public String getOib() {
    return oib;
  }

  public void setOib(String oib) {
    this.oib = oib;
  }

  @Column(name = "mail", length = 100)
  public String getMail() {
    return mail;
  }

  public void setMail(String mail) {
    this.mail = mail;
  }

  @Lob
  @Column(name = "picture")
  public byte[] getPicture() {
    return picture;
  }

  public void setPicture(byte[] picture) {
    this.picture = picture;
  }

  @Column(name = "picture_type", length = 50)
  public String getPictureType() {
    return pictureType;
  }

  public void setPictureType(String pictureType) {
    this.pictureType = pictureType;
  }

}
