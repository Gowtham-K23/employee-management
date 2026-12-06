
package com.employee.service;

import com.employee.dao.EmployeeDAO;
import com.employee.dao.EmployeeDAOImpl;
import com.employee.dto.EmployeeDTO;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDAO employeeDAO;

    public EmployeeServiceImpl() {
        this.employeeDAO = new EmployeeDAOImpl();
    }

    // Constructor injection
    public EmployeeServiceImpl(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Override
    public boolean addEmployee(EmployeeDTO employee) {

        validateEmployee(employee);

        return employeeDAO.addEmployee(employee);
    }

    @Override
    public EmployeeDTO getEmployeeById(int employeeId) {

        validateId(employeeId);

        return employeeDAO.getEmployeeById(employeeId);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        return employeeDAO.getAllEmployees();
    }

    @Override
    public boolean updateEmployee(EmployeeDTO employee) {

        validateEmployee(employee);
        validateId(employee.getEmployeeId());

        return employeeDAO.updateEmployee(employee);
    }

    @Override
    public boolean deleteEmployee(int employeeId) {

        validateId(employeeId);

        return employeeDAO.deleteEmployee(employeeId);
    }

    private void validateEmployee(EmployeeDTO employee) {

        if (employee == null) {
            throw new IllegalArgumentException(
                    "Employee cannot be null");
        }

        if (employee.getFirstName() == null ||
                employee.getFirstName().isBlank()) {
            throw new IllegalArgumentException(
                    "First name is required");
        }

        if (employee.getLastName() == null ||
                employee.getLastName().isBlank()) {
            throw new IllegalArgumentException(
                    "Last name is required");
        }

        if (employee.getEmail() == null ||
                !employee.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Invalid email address");
        }

        if (employee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                    "Salary must be greater than zero");
        }

        if (employee.getDepartmentId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid department ID");
        }
    }

    private void validateId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid employee ID");
        }
    }
}
