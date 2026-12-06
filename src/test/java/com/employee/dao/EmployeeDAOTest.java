
package com.employee.dao;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeDAOTest {

    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    private int departmentId;
    private int employeeId;

    private String email;

    @BeforeEach
    void setUp() {

        employeeDAO = new EmployeeDAOImpl();
        departmentDAO = new DepartmentDAOImpl();

        String departmentName = "TEST_" +
                UUID.randomUUID().toString().substring(0, 8);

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

        email = "test_" + UUID.randomUUID() + "@example.com";
    }

    @Test
    void testEmployeeCRUD() {

        // CREATE
        EmployeeDTO employee = new EmployeeDTO(
                0,
                "Test",
                "Employee",
                email,
                50000,
                departmentId
        );

        assertTrue(employeeDAO.addEmployee(employee));

        // READ
        EmployeeDTO saved = employeeDAO.getAllEmployees()
                .stream()
                .filter(e -> e.getEmail().equals(email))
                .findFirst()
                .orElseThrow();

        employeeId = saved.getEmployeeId();

        assertEquals("Test", saved.getFirstName());
        assertEquals(50000, saved.getSalary());

        // UPDATE
        saved.setSalary(60000);

        assertTrue(employeeDAO.updateEmployee(saved));

        EmployeeDTO updated =
                employeeDAO.getEmployeeById(employeeId);

        assertNotNull(updated);
        assertEquals(60000, updated.getSalary());

        // DELETE
        assertTrue(employeeDAO.deleteEmployee(employeeId));

        assertNull(employeeDAO.getEmployeeById(employeeId));

        employeeId = 0;
    }

    @AfterEach
    void cleanUp() {

        if (employeeId > 0) {
            employeeDAO.deleteEmployee(employeeId);
        }

        if (departmentId > 0) {
            departmentDAO.deleteDepartment(departmentId);
        }
    }
}
