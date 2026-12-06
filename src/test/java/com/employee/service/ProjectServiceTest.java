
package com.employee.service;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.dto.ProjectDTO;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ProjectServiceTest {

    private DepartmentService departmentService;
    private EmployeeService employeeService;
    private ProjectService projectService;

    private int departmentId;
    private int employeeId;
    private int projectId;

    private String projectName;

    @BeforeEach
    void setUp() {

        departmentService = new DepartmentServiceImpl();
        employeeService = new EmployeeServiceImpl();
        projectService = new ProjectServiceImpl();

        String unique = UUID.randomUUID()
                .toString().substring(0, 8);

        String departmentName = "SERVICE_" + unique;
        String email = "service_" + unique + "@example.com";

        projectName = "SERVICE_PROJECT_" + unique;

        // Create department
        departmentService.addDepartment(
                new DepartmentDTO(
                        0, departmentName, "Service Test Location"
                )
        );

        departmentId = departmentService.getAllDepartments()
                .stream()
                .filter(d -> d.getDepartmentName().equals(departmentName))
                .findFirst()
                .orElseThrow()
                .getDepartmentId();

        // Create employee
        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Service", "Employee",
                        email, 55000, departmentId
                )
        );

        employeeId = employeeService.getAllEmployees()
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
                "Service layer project testing",
                employeeId
        );

        assertTrue(projectService.addProject(project));

        // READ
        ProjectDTO saved = projectService.getAllProjects()
                .stream()
                .filter(p -> p.getProjectName().equals(projectName))
                .findFirst()
                .orElseThrow();

        projectId = saved.getProjectId();

        assertEquals(projectName, saved.getProjectName());

        // UPDATE
        saved.setDescription("Updated service project");

        assertTrue(projectService.updateProject(saved));

        ProjectDTO updated =
                projectService.getProjectById(projectId);

        assertNotNull(updated);

        assertEquals(
                "Updated service project",
                updated.getDescription()
        );

        // DELETE
        assertTrue(projectService.deleteProject(projectId));

        assertNull(projectService.getProjectById(projectId));

        projectId = 0;
    }

    @Test
    void testProjectValidation() {

        assertThrows(
                IllegalArgumentException.class,
                () -> projectService.addProject(null)
        );

        ProjectDTO invalid = new ProjectDTO(
                0, "", "Invalid project", employeeId
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> projectService.addProject(invalid)
        );
    }

    @AfterEach
    void cleanUp() {

        // Respect foreign key dependency order
        if (projectId > 0) {
            projectService.deleteProject(projectId);
        }

        if (employeeId > 0) {
            employeeService.deleteEmployee(employeeId);
        }

        if (departmentId > 0) {
            departmentService.deleteDepartment(departmentId);
        }
    }
}
