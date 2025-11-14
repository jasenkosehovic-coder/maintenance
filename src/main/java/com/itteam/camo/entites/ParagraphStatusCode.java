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
@Table(name = "paragraph_status_code"
    , catalog = "camo_maintenance"
)
public class ParagraphStatusCode implements java.io.Serializable {

  private Integer paragraphStatusId;
  private String code;
  private Boolean isClosed;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<ParagraphInformationComp> paragraphInformationComps = new HashSet<ParagraphInformationComp>(0);
  private Set<ParagraphInformationAc> paragraphInformationAcs = new HashSet<ParagraphInformationAc>(0);

  public ParagraphStatusCode() {
  }

  @Id
  @GeneratedValue(strategy = IDENTITY)
  @Column(name = "paragraph_status_id", unique = true, nullable = false)
  public Integer getParagraphStatusId() {
    return this.paragraphStatusId;
  }

  public void setParagraphStatusId(Integer paragraphStatusId) {
    this.paragraphStatusId = paragraphStatusId;
  }

  @Column(name = "code", nullable = false)
  public String getCode() {
    return this.code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  @Column(name = "is_closed")
  public Boolean getIsClosed() {
    return this.isClosed;
  }

  public void setIsClosed(Boolean isClosed) {
    this.isClosed = isClosed;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "paragraphStatusCode")
  public Set<ParagraphInformationComp> getParagraphInformationComps() {
    return this.paragraphInformationComps;
  }

  public void setParagraphInformationComps(Set<ParagraphInformationComp> paragraphInformationComps) {
    this.paragraphInformationComps = paragraphInformationComps;
  }

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "paragraphStatusCode")
  public Set<ParagraphInformationAc> getParagraphInformationAcs() {
    return this.paragraphInformationAcs;
  }

  public void setParagraphInformationAcs(Set<ParagraphInformationAc> paragraphInformationAcs) {
    this.paragraphInformationAcs = paragraphInformationAcs;
  }

}


