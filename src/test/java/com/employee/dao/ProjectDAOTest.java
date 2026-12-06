
package com.employee.dao;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.dto.ProjectDTO;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ProjectDAOTest {

    private ProjectDAO projectDAO;
    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    private int departmentId;
    private int employeeId;
    private int projectId;

    private String projectName;

    @BeforeEach
    void setUp() {

        projectDAO = new ProjectDAOImpl();
        employeeDAO = new EmployeeDAOImpl();
        departmentDAO = new DepartmentDAOImpl();

        String unique = UUID.randomUUID()
                .toString().substring(0, 8);

        String departmentName = "TEST_" + unique;
        String email = "test_" + unique + "@example.com";

        projectName = "TEST_PROJECT_" + unique;

        // Create prerequisite department
        departmentDAO.addDepartment(
                new DepartmentDTO(
                        0, departmentName, "Test Location"
                )
        );

        departmentId = departmentDAO.getAllDepartments()
                .stream()
                .filter(d -> d.getDepartmentName().equals(departmentName))
                .findFirst()
                .orElseThrow()
                .getDepartmentId();

        // Create prerequisite employee
        employeeDAO.addEmployee(
                new EmployeeDTO(
                        0, "Test", "Employee",
                        email, 50000, departmentId
                )
        );

        employeeId = employeeDAO.getAllEmployees()
                .stream()
                .filter(e -> e.getEmail().equals(email))
                .findFirst()
                .orElseThrow()
                .getEmployeeId();
    }

    @Test
    void testProjectCRUD() {

        // CREATE
        ProjectDTO project = new ProjectDTO(
                0,
                projectName,
                "Testing project description",
                employeeId
        );

        assertTrue(projectDAO.addProject(project));

        // READ
        ProjectDTO saved = projectDAO.getAllProjects()
                .stream()
                .filter(p -> p.getProjectName().equals(projectName))
                .findFirst()
                .orElseThrow();

        projectId = saved.getProjectId();

        assertEquals(projectName, saved.getProjectName());

        // UPDATE
        saved.setDescription("Updated project description");

        assertTrue(projectDAO.updateProject(saved));

        ProjectDTO updated =
                projectDAO.getProjectById(projectId);

        assertNotNull(updated);

        assertEquals(
                "Updated project description",
                updated.getDescription()
        );

        // DELETE
        assertTrue(projectDAO.deleteProject(projectId));

        assertNull(projectDAO.getProjectById(projectId));

        projectId = 0;
    }

    @AfterEach
    void cleanUp() {

        if (projectId > 0) {
            projectDAO.deleteProject(projectId);
        }

        if (employeeId > 0) {
            employeeDAO.deleteEmployee(employeeId);
        }

        if (departmentId > 0) {
            departmentDAO.deleteDepartment(departmentId);
        }
    }
}
