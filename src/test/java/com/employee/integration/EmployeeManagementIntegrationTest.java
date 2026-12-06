
package com.employee.integration;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.dto.ProjectDTO;

import com.employee.service.DepartmentService;
import com.employee.service.DepartmentServiceImpl;

import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;

import com.employee.service.ProjectService;
import com.employee.service.ProjectServiceImpl;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeManagementIntegrationTest {

    @Test
    void testCompleteEmployeeManagementWorkflow() {

        DepartmentService departmentService =
                new DepartmentServiceImpl();

        EmployeeService employeeService =
                new EmployeeServiceImpl();

        ProjectService projectService =
                new ProjectServiceImpl();

        int departmentId = 0;
        int employeeId = 0;
        int projectId = 0;

        String unique = UUID.randomUUID()
                .toString().substring(0, 8);

        String departmentName = "INTEGRATION_" + unique;
        String email = "integration_" + unique + "@example.com";
        String projectName = "INTEGRATION_PROJECT_" + unique;

        try {

            // STEP 1: Create Department

            DepartmentDTO department = new DepartmentDTO(
                    0, departmentName, "Integration Location"
            );

            assertTrue(
                    departmentService.addDepartment(department)
            );

            DepartmentDTO savedDepartment =
                    departmentService.getAllDepartments()
                            .stream()
                            .filter(d -> d.getDepartmentName()
                                    .equals(departmentName))
                            .findFirst()
                            .orElseThrow();

            departmentId = savedDepartment.getDepartmentId();

            assertNotNull(
                    departmentService.getDepartmentById(departmentId)
            );

            // STEP 2: Create Employee

            EmployeeDTO employee = new EmployeeDTO(
                    0,
                    "Integration",
                    "Employee",
                    email,
                    70000,
                    departmentId
            );

            assertTrue(
                    employeeService.addEmployee(employee)
            );

            EmployeeDTO savedEmployee =
                    employeeService.getAllEmployees()
                            .stream()
                            .filter(e -> e.getEmail().equals(email))
                            .findFirst()
                            .orElseThrow();

            employeeId = savedEmployee.getEmployeeId();

            assertEquals(
                    departmentId,
                    savedEmployee.getDepartmentId()
            );

            // STEP 3: Create Project

            ProjectDTO project = new ProjectDTO(
                    0,
                    projectName,
                    "End-to-end integration project",
                    employeeId
            );

            assertTrue(
                    projectService.addProject(project)
            );

            ProjectDTO savedProject =
                    projectService.getAllProjects()
                            .stream()
                            .filter(p -> p.getProjectName()
                                    .equals(projectName))
                            .findFirst()
                            .orElseThrow();

            projectId = savedProject.getProjectId();

            assertEquals(
                    employeeId,
                    savedProject.getEmployeeId()
            );

            // STEP 4: Verify complete workflow

            DepartmentDTO verifiedDepartment =
                    departmentService.getDepartmentById(departmentId);

            EmployeeDTO verifiedEmployee =
                    employeeService.getEmployeeById(employeeId);

            ProjectDTO verifiedProject =
                    projectService.getProjectById(projectId);

            assertNotNull(verifiedDepartment);
            assertNotNull(verifiedEmployee);
            assertNotNull(verifiedProject);

            assertEquals(
                    departmentName,
                    verifiedDepartment.getDepartmentName()
            );

            assertEquals(
                    email,
                    verifiedEmployee.getEmail()
            );

            assertEquals(
                    projectName,
                    verifiedProject.getProjectName()
            );

            System.out.println(
                    "End-to-end integration test passed."
            );

        } finally {

            // STEP 5: Cleanup in foreign-key order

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
}
