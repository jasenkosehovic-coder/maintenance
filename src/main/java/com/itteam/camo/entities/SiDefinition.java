package com.itteam.camo.entities;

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
@Table(name = "si_definition"
    , catalog = "camo_maintenance"
)
public class SiDefinition implements java.io.Serializable {

  private int siDefinitionId;
  private SiClassification siClassification;
  private SiIssuer siIssuer;
  private SiType siType;
  private String issueNumber;
  private LocalDate publishDate;
  private LocalDate effectiveDate;
  private String title;
  private String sysCreatedBy;
  private LocalDateTime sysCreatedDate;
  private String sysModifiedBy;
  private LocalDateTime sysModifiedDate;
  private Set<ParagraphInformationComp> paragraphInformationComps = new HashSet<ParagraphInformationComp>(0);

  public SiDefinition() {
  }

  @Id
  @Column(name = "si_definition_id", unique = true, nullable = false)
  public int getSiDefinitionId() {
    return this.siDefinitionId;
  }

  public void setSiDefinitionId(int siDefinitionId) {
    this.siDefinitionId = siDefinitionId;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "si_classification_id")
  public SiClassification getSiClassification() {
    return this.siClassification;
  }

  public void setSiClassification(SiClassification siClassification) {
    this.siClassification = siClassification;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "si_issuer_id")
  public SiIssuer getSiIssuer() {
    return this.siIssuer;
  }

  public void setSiIssuer(SiIssuer siIssuer) {
    this.siIssuer = siIssuer;
  }

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "si_type_id")
  public SiType getSiType() {
    return this.siType;
  }

  public void setSiType(SiType siType) {
    this.siType = siType;
  }

  @Column(name = "issue_number")
  public String getIssueNumber() {
    return this.issueNumber;
  }

  public void setIssueNumber(String issueNumber) {
    this.issueNumber = issueNumber;
  }

  @Column(name = "publish_date", length = 10)
  public LocalDate getPublishDate() {
    return this.publishDate;
  }

  public void setPublishDate(LocalDate publishDate) {
    this.publishDate = publishDate;
  }

  @Column(name = "effective_date", length = 10)
  public LocalDate getEffectiveDate() {
    return this.effectiveDate;
  }

  public void setEffectiveDate(LocalDate effectiveDate) {
    this.effectiveDate = effectiveDate;
  }

  @Column(name = "title")
  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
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

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "siDefinition")
  public Set<ParagraphInformationComp> getParagraphInformationComps() {
    return this.paragraphInformationComps;
  }

  public void setParagraphInformationComps(Set<ParagraphInformationComp> paragraphInformationComps) {
    this.paragraphInformationComps = paragraphInformationComps;
  }

}


