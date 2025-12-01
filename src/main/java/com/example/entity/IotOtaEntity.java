package com.example.entity;


/**
 * OTA升级信息实体类
 */
public class IotOtaEntity {
    private Integer id;
    private String ProjectId;
    private String name;
    private String cpu;
    private String manufacture;
    private String version;
    private String ReleaseNotes;
    private String PackageUrl;
    private String description;
    private String createdAt;
    private String updatedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getManufacture() {
        return manufacture;
    }

    public void setManufacture(String manufacture) {
        this.manufacture = manufacture;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjectId() {
        return ProjectId;
    }

    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    public String getReleaseNotes() {
        return ReleaseNotes;
    }

    public void setReleaseNotes(String ReleaseNotes) {
        this.ReleaseNotes = ReleaseNotes;
    }

    public String getPackageUrl() {
        return PackageUrl;
    }

    public void setPackageUrl(String PackageUrl) {
        this.PackageUrl = PackageUrl;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }


}