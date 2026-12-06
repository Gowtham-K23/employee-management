
package com.employee.dao;

import com.employee.dbconfig.DBConnection;
import com.employee.dto.DepartmentDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAOImpl implements DepartmentDAO {

    @Override
    public boolean addDepartment(DepartmentDTO department) {

        String sql = "INSERT INTO departments " +
                "(department_name, location) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department.getDepartmentName());
            ps.setString(2, department.getLocation());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to add department", e);
        }
    }

    @Override
    public DepartmentDTO getDepartmentById(int departmentId) {

        String sql = "SELECT * FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new DepartmentDTO(
                            rs.getInt("department_id"),
                            rs.getString("department_name"),
                            rs.getString("location")
                    );
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch department", e);
        }
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {

        List<DepartmentDTO> departments = new ArrayList<>();

        String sql = "SELECT * FROM departments";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                DepartmentDTO department = new DepartmentDTO(
                        rs.getInt("department_id"),
                        rs.getString("department_name"),
                        rs.getString("location")
                );

                departments.add(department);
            }

            return departments;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch departments", e);
        }
    }

    @Override
    public boolean updateDepartment(DepartmentDTO department) {

        String sql = "UPDATE departments SET " +
                "department_name = ?, location = ? " +
                "WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department.getDepartmentName());
            ps.setString(2, department.getLocation());
            ps.setInt(3, department.getDepartmentId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update department", e);
        }
    }

    @Override
    public boolean deleteDepartment(int departmentId) {

        String sql = "DELETE FROM departments WHERE department_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete department", e);
        }
    }
}
