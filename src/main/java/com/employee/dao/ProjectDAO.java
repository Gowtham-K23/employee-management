
package com.employee.dao;

import com.employee.dto.ProjectDTO;
import java.util.List;

public interface ProjectDAO {

    boolean addProject(ProjectDTO project);

    ProjectDTO getProjectById(int projectId);

    List<ProjectDTO> getAllProjects();

    boolean updateProject(ProjectDTO project);

    boolean deleteProject(int projectId);
}
