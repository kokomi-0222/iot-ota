
package com.example.dto;


public class IotOtaDto {
    private String ProjectId;
    private String name;
    private String cpu;
    private String manufacture;
    private String version;
    private String ReleaseNotes;
    private String PackageUrl;
    private String description;

    public String getProjectId() {
        return ProjectId;
    }

    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


}