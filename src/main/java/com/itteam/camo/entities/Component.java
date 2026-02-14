package com.itteam.camo.entities;// default package
// Generated 6 Jan 2026, 22:18:37 by Hibernate Tools 5.4.11.Final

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

import static jakarta.persistence.GenerationType.IDENTITY;

@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "component"
        , catalog = "camo_maintenance"
)
public class Component implements java.io.Serializable {

    private Integer componentId;
    private Aircraft aircraft;
    private Companies companies;
    private Positions positions;
    private Users users;
    private String partNumber;
    private String serialNumber;
    private String makeName;
    private String modelName;
    private String parentPartNumber;
    private String parentSerialNumber;
    private String group;
    private LocalDate manufacturingDate;
    private String name;
    private String status;
    private LocalDate installDate;
    private Integer installCycles;
    private String installHours;
    private Integer csn;
    private String tsn;
    private Integer csi;
    private String tsi;
    private Integer cso;
    private String tso;
    private LocalDate limitDate;
    private Integer limitCycles;
    private String limitHours;
    private String replaceComponentSerial;
    private String ata;
    private Boolean active;
    private String sysCreatedBy;
    @CreatedDate
    @Column(name = "sys_created_date", nullable = false, updatable = false, length = 26)
    private LocalDateTime sysCreatedDate;
    private String sysModifiedBy;
    @LastModifiedDate
    @Column(name = "sys_modified_date", length = 26)
    private LocalDateTime sysModifiedDate;
    private Set<DefectComponent> defectComponents = new HashSet<DefectComponent>(0);
    private Set<ParagraphInformationComp> paragraphInformationComps = new HashSet<ParagraphInformationComp>(0);
    private Set<TaskInitializeComponent> taskInitializeComponents = new HashSet<TaskInitializeComponent>(0);

    public Component() {
    }

    public Component(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "component_id", unique = true, nullable = false)
    public Integer getComponentId() {
        return this.componentId;
    }

    public void setComponentId(Integer componentId) {
        this.componentId = componentId;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_id")
    public Aircraft getAircraft() {
        return this.aircraft;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    public Companies getCompanies() {
        return this.companies;
    }

    public void setCompanies(Companies companies) {
        this.companies = companies;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "position_id")
    public Positions getPositions() {
        return this.positions;
    }

    public void setPositions(Positions positions) {
        this.positions = positions;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    public Users getUsers() {
        return this.users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    @Column(name = "part_number", length = 50)
    public String getPartNumber() {
        return this.partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    @Column(name = "serial_number", nullable = false, length = 50)
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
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

    @Column(name = "parent_part_number", length = 50)
    public String getParentPartNumber() {
        return this.parentPartNumber;
    }

    public void setParentPartNumber(String parentPartNumber) {
        this.parentPartNumber = parentPartNumber;
    }

    @Column(name = "parent_serial_number", length = 50)
    public String getParentSerialNumber() {
        return this.parentSerialNumber;
    }

    public void setParentSerialNumber(String parentSerialNumber) {
        this.parentSerialNumber = parentSerialNumber;
    }

    @Column(name = "`group`", length = 100)
    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    @Column(name = "manufacturing_date", length = 10)
    public LocalDate getManufacturingDate() {
        return this.manufacturingDate;
    }

    public void setManufacturingDate(LocalDate manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }

    @Column(name = "name", length = 100)
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "cycles_since_new")
    public Integer getCsn() {
        return this.csn;
    }

    public void setCsn(Integer csn) {
        this.csn = csn;
    }

    @Column(name = "time_since_new", length = 20)
    public String getTsn() {
        return this.tsn;
    }

    public void setTsn(String tsn) {
        this.tsn = tsn;
    }

    @Column(name = "cycles_since_install")
    public Integer getCsi() {
        return this.csi;
    }

    public void setCsi(Integer csi) {
        this.csi = csi;
    }

    @Column(name = "time_since_install", length = 20)
    public String getTsi() {
        return this.tsi;
    }

    public void setTsi(String tsi) {
        this.tsi = tsi;
    }

    @Column(name = "cycles_since_overhaul")
    public Integer getCso() {
        return this.cso;
    }

    public void setCso(Integer cso) {
        this.cso = cso;
    }

    @Column(name = "time_since_overhaul", length = 20)
    public String getTso() {
        return this.tso;
    }

    public void setTso(String tso) {
        this.tso = tso;
    }

    @Column(name = "install_cycles")
    public Integer getInstallCycles() {
        return this.installCycles;
    }

    public void setInstallCycles(Integer installCycles) {
        this.installCycles = installCycles;
    }

    @Column(name = "install_date", length = 10)
    public LocalDate getInstallDate() {
        return this.installDate;
    }

    public void setInstallDate(LocalDate installDate) {
        this.installDate = installDate;
    }

    @Column(name = "install_hours", length = 20)
    public String getInstallHours() {
        return this.installHours;
    }

    public void setInstallHours(String installHours) {
        this.installHours = installHours;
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

    @Column(name = "active")
    public Boolean getActive() {
        return this.active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Column(name = "replace_component_serial", length = 50)
    public String getReplaceComponentSerial() {
        return this.replaceComponentSerial;
    }

    public void setReplaceComponentSerial(String replaceComponentSerial) {
        this.replaceComponentSerial = replaceComponentSerial;
    }

    @Column(name = "status", length = 20)
    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Column(name = "limit_cycles")
    public Integer getLimitCycles() {
        return this.limitCycles;
    }

    public void setLimitCycles(Integer limitCycles) {
        this.limitCycles = limitCycles;
    }

    @Column(name = "limit_date", length = 10)
    public LocalDate getLimitDate() {
        return this.limitDate;
    }

    public void setLimitDate(LocalDate limitDate) {
        this.limitDate = limitDate;
    }

    @Column(name = "limit_hours", length = 20)
    public String getLimitHours() {
        return this.limitHours;
    }

    public void setLimitHours(String limitHours) {
        this.limitHours = limitHours;
    }

    @Column(name = "ata", length = 20)
    public String getAta() {
        return this.ata;
    }

    public void setAta(String ata) {
        this.ata = ata;
    }
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
    public Set<DefectComponent> getDefectComponents() {
        return this.defectComponents;
    }

    public void setDefectComponents(Set<DefectComponent> defectComponents) {
        this.defectComponents = defectComponents;
    }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
    public Set<ParagraphInformationComp> getParagraphInformationComps() {
        return this.paragraphInformationComps;
    }

    public void setParagraphInformationComps(Set<ParagraphInformationComp> paragraphInformationComps) {
        this.paragraphInformationComps = paragraphInformationComps;
    }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "component")
    public Set<TaskInitializeComponent> getTaskInitializeComponents() {
        return this.taskInitializeComponents;
    }

    public void setTaskInitializeComponents(Set<TaskInitializeComponent> taskInitializeComponents) {
        this.taskInitializeComponents = taskInitializeComponents;
    }
}