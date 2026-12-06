
package com.employee.service;

import com.employee.dto.DepartmentDTO;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentServiceTest {

    private DepartmentService departmentService;

    private String departmentName;
    private int departmentId;

    @BeforeEach
    void setUp() {
        departmentService = new DepartmentServiceImpl();

        departmentName = "SERVICE_" +
                UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    void testDepartmentCRUD() {

        // CREATE
        DepartmentDTO department = new DepartmentDTO(
                0, departmentName, "Service Test Location"
        );

        assertTrue(departmentService.addDepartment(department));

        // READ
        DepartmentDTO saved = departmentService.getAllDepartments()
                .stream()
                .filter(d -> d.getDepartmentName().equals(departmentName))
                .findFirst()
                .orElseThrow();

        departmentId = saved.getDepartmentId();

        assertEquals(departmentName, saved.getDepartmentName());

        // UPDATE
        saved.setLocation("Updated Service Location");

        assertTrue(departmentService.updateDepartment(saved));

        DepartmentDTO updated =
                departmentService.getDepartmentById(departmentId);

        assertNotNull(updated);
        assertEquals("Updated Service Location", updated.getLocation());

        // DELETE
        assertTrue(departmentService.deleteDepartment(departmentId));

        assertNull(departmentService.getDepartmentById(departmentId));

        departmentId = 0;
    }

    @Test
    void testDepartmentValidation() {

        // Null department should be rejected
        assertThrows(
                IllegalArgumentException.class,
                () -> departmentService.addDepartment(null)
        );

        // Empty department name should be rejected
        DepartmentDTO invalid = new DepartmentDTO(
                0, "", "Chennai"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> departmentService.addDepartment(invalid)
        );
    }

    @AfterEach
    void cleanUp() {
        if (departmentId > 0) {
            departmentService.deleteDepartment(departmentId);
        }
    }
}
