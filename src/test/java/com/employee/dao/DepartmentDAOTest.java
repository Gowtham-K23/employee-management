
package com.employee.dao;

import com.employee.dto.DepartmentDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentDAOTest {

    private DepartmentDAO departmentDAO;

    private String departmentName;
    private int departmentId;

    @BeforeEach
    void setUp() {
        departmentDAO = new DepartmentDAOImpl();

        departmentName = "TEST_" +
                UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    void testDepartmentCRUD() {

        // CREATE
        DepartmentDTO department = new DepartmentDTO(
                0, departmentName, "Test Location"
        );

        assertTrue(departmentDAO.addDepartment(department));

        // READ
        DepartmentDTO saved = departmentDAO.getAllDepartments()
                .stream()
                .filter(d -> d.getDepartmentName().equals(departmentName))
                .findFirst()
                .orElseThrow();

        departmentId = saved.getDepartmentId();

        assertEquals(departmentName, saved.getDepartmentName());
        assertEquals("Test Location", saved.getLocation());

        // UPDATE
        saved.setLocation("Updated Location");

        assertTrue(departmentDAO.updateDepartment(saved));

        DepartmentDTO updated =
                departmentDAO.getDepartmentById(departmentId);

        assertNotNull(updated);
        assertEquals("Updated Location", updated.getLocation());

        // DELETE
        assertTrue(departmentDAO.deleteDepartment(departmentId));

        assertNull(departmentDAO.getDepartmentById(departmentId));

        departmentId = 0;
    }

    @AfterEach
    void cleanUp() {

        if (departmentId > 0) {
            departmentDAO.deleteDepartment(departmentId);
        }
    }
}
