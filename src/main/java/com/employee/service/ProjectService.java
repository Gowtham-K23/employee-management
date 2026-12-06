
package com.employee.service;

import com.employee.dto.ProjectDTO;
import java.util.List;

public interface ProjectService {

    boolean addProject(ProjectDTO project);

    ProjectDTO getProjectById(int projectId);

    List<ProjectDTO> getAllProjects();

    boolean updateProject(ProjectDTO project);

    boolean deleteProject(int projectId);
}
