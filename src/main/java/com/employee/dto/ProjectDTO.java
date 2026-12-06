
package com.employee.dto;

public class ProjectDTO {

    private int projectId;
    private String projectName;
    private String description;
    private int employeeId;

    public ProjectDTO() {
    }

    public ProjectDTO(int projectId,
                      String projectName,
                      String description,
                      int employeeId) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.description = description;
        this.employeeId = employeeId;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "ProjectDTO{" +
                "projectId=" + projectId +
                ", projectName='" + projectName + '\'' +
                ", description='" + description + '\'' +
                ", employeeId=" + employeeId +
                '}';
    }
}
