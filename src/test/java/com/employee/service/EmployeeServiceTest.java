
package com.employee.service;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private DepartmentService departmentService;
    private EmployeeService employeeService;

    private int departmentId;
    private int employeeId;

    private String email;

    @BeforeEach
    void setUp() {

        departmentService = new DepartmentServiceImpl();
        employeeService = new EmployeeServiceImpl();

        String unique = UUID.randomUUID()
                .toString().substring(0, 8);

        String departmentName = "SERVICE_" + unique;
        email = "service_" + unique + "@example.com";

        // Create prerequisite department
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
    }

    @Test
    void testEmployeeCRUD() {

        // CREATE
        EmployeeDTO employee = new EmployeeDTO(
                0, "Service", "Employee",
                email, 55000, departmentId
        );

        assertTrue(employeeService.addEmployee(employee));

        // READ
        EmployeeDTO saved = employeeService.getAllEmployees()
                .stream()
                .filter(e -> e.getEmail().equals(email))
                .findFirst()
                .orElseThrow();

        employeeId = saved.getEmployeeId();

        assertEquals("Service", saved.getFirstName());
        assertEquals(55000.0, saved.getSalary(), 0.001);

        // UPDATE
        saved.setSalary(65000);

        assertTrue(employeeService.updateEmployee(saved));

        EmployeeDTO updated =
                employeeService.getEmployeeById(employeeId);

        assertNotNull(updated);
        assertEquals(65000.0, updated.getSalary(), 0.001);

        // DELETE
        assertTrue(employeeService.deleteEmployee(employeeId));

        assertNull(employeeService.getEmployeeById(employeeId));

        employeeId = 0;
    }

    @Test
    void testEmployeeValidation() {

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(null)
        );

        EmployeeDTO invalid = new EmployeeDTO(
                0, "", "Employee",
                email, 55000, departmentId
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(invalid)
        );
    }

    @AfterEach
    void cleanUp() {

        if (employeeId > 0) {
            employeeService.deleteEmployee(employeeId);
        }

        if (departmentId > 0) {
            departmentService.deleteDepartment(departmentId);
        }
    }
}
