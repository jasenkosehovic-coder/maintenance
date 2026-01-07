package com.itteam.camo.entites;// default package
// Generated 6 Jan 2026, 22:18:37 by Hibernate Tools 5.4.11.Final

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.GenerationType.IDENTITY;

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "part"
        , catalog = "camo_maintenance"
)
public class Part implements java.io.Serializable {

    private String number;
    private String name;
    private String makeName;
    private String modelName;
    private String sysCreatedBy;
    private Integer aircraftId;
    @CreatedDate
    @Column(name = "sys_created_date", nullable = false, updatable = false, length = 26)
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    @LastModifiedDate
    @Column(name = "sys_modified_date", length = 26)
    private LocalDateTime sysModifiedDate;
    private Set<Component> components = new HashSet<Component>(0);

    public Part() {
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "number", unique = true, nullable = false, length = 50)
    public String getNumber() {
        return this.number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Column(name = "name", length = 65535)
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "make_name", length = 50)
    public String getMakeName() {
        return this.makeName;
    }

    public void setMakeName(String makeName) {
        this.makeName = makeName;
    }

    @Column(name = "model_name", length = 50)
    public String getModelName() {
        return this.modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    @Column(name = "aircraft_id")
    public Integer getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(Integer aircraftId) {
        this.aircraftId = aircraftId;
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "part")
    public Set<Component> getComponents() {
        return this.components;
    }

    public void setComponents(Set<Component> components) {
        this.components = components;
    }
}