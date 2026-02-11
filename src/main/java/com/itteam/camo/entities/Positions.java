package com.itteam.camo.entities;// default package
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
@Table(name = "positions"
        , catalog = "camo_maintenance"
)
public class Positions implements java.io.Serializable {

    private Integer positionId;
    private String description;
    private String name;
    private String ata;
    private Integer aircraftId;
    private String sysCreatedBy;
    @CreatedDate
    @Column(name = "sys_created_date", nullable = false, updatable = false, length = 26)
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    @LastModifiedDate
    @Column(name = "sys_modified_date", length = 26)
    private LocalDateTime sysModifiedDate;
    private boolean active;
    private Set<Component> components = new HashSet<Component>(0);

    public Positions() {
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "position_id", unique = true, nullable = false)
    public Integer getPositionId() {
        return positionId;
    }

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
    }

    @Column(name = "description", length = 255)
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(name = "name", length = 50, nullable = false)
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "ata", length = 50)
    public String getAta() {
        return this.ata;
    }

    public void setAta(String ata) {
        this.ata = ata;
    }

    @Column(name = "aircraft_id")
    public Integer getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(Integer aircraftId) {
        this.aircraftId = aircraftId;
    }

    @Column(name = "sys_created_by", length = 50)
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

    @Column(name = "sys_modified_by", length = 50)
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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "positions")
    public Set<Component> getComponents() {
        return this.components;
    }

    public void setComponents(Set<Component> components) {
        this.components = components;
    }
}
