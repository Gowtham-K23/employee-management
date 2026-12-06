
package com.employee.service;

import com.employee.dao.ProjectDAO;
import com.employee.dao.ProjectDAOImpl;
import com.employee.dto.ProjectDTO;

import java.util.List;

public class ProjectServiceImpl implements ProjectService {

    private final ProjectDAO projectDAO;

    public ProjectServiceImpl() {
        this.projectDAO = new ProjectDAOImpl();
    }

    // Constructor injection
    public ProjectServiceImpl(ProjectDAO projectDAO) {
        this.projectDAO = projectDAO;
    }

    @Override
    public boolean addProject(ProjectDTO project) {

        validateProject(project);

        return projectDAO.addProject(project);
    }

    @Override
    public ProjectDTO getProjectById(int projectId) {

        validateId(projectId);

        return projectDAO.getProjectById(projectId);
    }

    @Override
    public List<ProjectDTO> getAllProjects() {

        return projectDAO.getAllProjects();
    }

    @Override
    public boolean updateProject(ProjectDTO project) {

        validateProject(project);
        validateId(project.getProjectId());

        return projectDAO.updateProject(project);
    }

    @Override
    public boolean deleteProject(int projectId) {

        validateId(projectId);

        return projectDAO.deleteProject(projectId);
    }

    private void validateProject(ProjectDTO project) {

        if (project == null) {
            throw new IllegalArgumentException(
                    "Project cannot be null");
        }

        if (project.getProjectName() == null ||
                project.getProjectName().isBlank()) {
            throw new IllegalArgumentException(
                    "Project name is required");
        }

        if (project.getEmployeeId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid employee ID");
        }
    }

    private void validateId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid project ID");
        }
    }
}
