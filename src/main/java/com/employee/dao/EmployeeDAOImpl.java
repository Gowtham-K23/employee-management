
package com.employee.dao;

import com.employee.dbconfig.DBConnection;
import com.employee.dto.EmployeeDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public boolean addEmployee(EmployeeDTO employee) {

        String sql = "INSERT INTO employees " +
                "(first_name, last_name, email, salary, department_id) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setString(3, employee.getEmail());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getDepartmentId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to add employee", e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch employee", e);
        }
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        List<EmployeeDTO> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(mapEmployee(rs));
            }

            return employees;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch employees", e);
        }
    }

    @Override
    public boolean updateEmployee(EmployeeDTO employee) {

        String sql = "UPDATE employees SET " +
                "first_name = ?, last_name = ?, email = ?, " +
                "salary = ?, department_id = ? " +
                "WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setString(3, employee.getEmail());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getDepartmentId());
            ps.setInt(6, employee.getEmployeeId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update employee", e);
        }
    }

    @Override
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete employee", e);
        }
    }

    private EmployeeDTO mapEmployee(ResultSet rs) throws SQLException {

        return new EmployeeDTO(
                rs.getInt("employee_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("email"),
                rs.getDouble("salary"),
                rs.getInt("department_id")
        );
    }
}
