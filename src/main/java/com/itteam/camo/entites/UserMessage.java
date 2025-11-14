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
@Table(name = "user_message"
    , catalog = "camo_maintenance"
)
public class UserMessage implements java.io.Serializable {

  private String code;
  private String description;
  private String message;
  private LocalDate dateFrom;
  private LocalDate dateTo;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private String typeMessage;

  public UserMessage() {
  }

  @Id
  @Column(name = "code", unique = true, nullable = false, length = 50)
  public String getCode() {
    return this.code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  @Column(name = "description", length = 250)
  public String getDescription() {
    return this.description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  @Column(name = "message", length = 350)
  public String getMessage() {
    return this.message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  @Column(name = "date_from", length = 10)
  public LocalDate getDateFrom() {
    return this.dateFrom;
  }

  public void setDateFrom(LocalDate dateFrom) {
    this.dateFrom = dateFrom;
  }

  @Column(name = "date_to", length = 10)
  public LocalDate getDateTo() {
    return this.dateTo;
  }

  public void setDateTo(LocalDate dateTo) {
    this.dateTo = dateTo;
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

  @Column(name = "type_message", length = 10)
  public String getTypeMessage() {
    return this.typeMessage;
  }

  public void setTypeMessage(String typeMessage) {
    this.typeMessage = typeMessage;
  }

}


