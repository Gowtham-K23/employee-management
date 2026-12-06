
package com.employee.service;

import com.employee.dao.DepartmentDAO;
import com.employee.dao.DepartmentDAOImpl;
import com.employee.dto.DepartmentDTO;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentDAO departmentDAO;

    public DepartmentServiceImpl() {
        this.departmentDAO = new DepartmentDAOImpl();
    }

    // Constructor injection
    public DepartmentServiceImpl(DepartmentDAO departmentDAO) {
        this.departmentDAO = departmentDAO;
    }

    @Override
    public boolean addDepartment(DepartmentDTO department) {

        validateDepartment(department);

        return departmentDAO.addDepartment(department);
    }

    @Override
    public DepartmentDTO getDepartmentById(int departmentId) {

        validateId(departmentId);

        return departmentDAO.getDepartmentById(departmentId);
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {

        return departmentDAO.getAllDepartments();
    }

    @Override
    public boolean updateDepartment(DepartmentDTO department) {

        validateDepartment(department);
        validateId(department.getDepartmentId());

        return departmentDAO.updateDepartment(department);
    }

    @Override
    public boolean deleteDepartment(int departmentId) {

        validateId(departmentId);

        return departmentDAO.deleteDepartment(departmentId);
    }

    private void validateDepartment(DepartmentDTO department) {

        if (department == null) {
            throw new IllegalArgumentException(
                    "Department cannot be null");
        }

        if (department.getDepartmentName() == null ||
                department.getDepartmentName().isBlank()) {
            throw new IllegalArgumentException(
                    "Department name is required");
        }

        if (department.getLocation() == null ||
                department.getLocation().isBlank()) {
            throw new IllegalArgumentException(
                    "Department location is required");
        }
    }

    private void validateId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid department ID");
        }
    }
}
