package com.itteam.camo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Builder
@Entity
@Table(name = "companies"
        , catalog = "camo_maintenance"
)
public class Companies implements java.io.Serializable {

    private int companyId;
    private String name;
    private String address;
    private String web;
    private String sysCreatedBy;
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    private LocalDateTime sysModifiedDate;
    private boolean active;
    private String oib;
    private String mail;
    private String city;
    private Countries country;
    private byte[] picture;
    private String pictureType;
    private Set<Aircraft> aircrafts = new HashSet<Aircraft>(0);
    private Set<Users> userses = new HashSet<Users>(0);

    public Companies() {
    }

    @Id
    @Column(name = "company_id", unique = true, nullable = false)
    public int getCompanyId() {
        return this.companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    @Column(name = "name", nullable = false)
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "address")
    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Column(name = "web")
    public String getWeb() {
        return this.web;
    }

    public void setWeb(String web) {
        this.web = web;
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
    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Column(name = "oib", length = 13)
    public String getOib() {
        return this.oib;
    }

    public void setOib(String oib) {
        this.oib = oib;
    }

    @Column(name = "mail", length = 100)
    public String getMail() {
        return this.mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    @Column(name = "city", length = 100)
    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Lob
    @Column(name = "picture")
    public byte[] getPicture() {
        return picture;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

    @Column(name = "picture_type", length = 10)
    public String getPictureType() {
        return pictureType;
    }

    public void setPictureType(String pictureType) {
        this.pictureType = pictureType;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", insertable = false, updatable = false)
    public Countries getCountry() {
        return this.country;
    }

    public void setCountry(Countries country) {
        this.country = country;
    }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "companies")
    public Set<Aircraft> getAircrafts() {
        return this.aircrafts;
    }

    public void setAircrafts(Set<Aircraft> aircrafts) {
        this.aircrafts = aircrafts;
    }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "companies")
    public Set<Users> getUserses() {
        return this.userses;
    }

    public void setUserses(Set<Users> userses) {
        this.userses = userses;
    }
}
