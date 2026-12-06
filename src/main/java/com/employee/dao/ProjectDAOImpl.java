
package com.employee.dao;

import com.employee.dbconfig.DBConnection;
import com.employee.dto.ProjectDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAOImpl implements ProjectDAO {

    @Override
    public boolean addProject(ProjectDTO project) {

        String sql = "INSERT INTO projects " +
                "(project_name, description, employee_id) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectName());
            ps.setString(2, project.getDescription());
            ps.setInt(3, project.getEmployeeId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to add project", e);
        }
    }

    @Override
    public ProjectDTO getProjectById(int projectId) {

        String sql = "SELECT * FROM projects WHERE project_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProject(rs);
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch project", e);
        }
    }

    @Override
    public List<ProjectDTO> getAllProjects() {

        List<ProjectDTO> projects = new ArrayList<>();

        String sql = "SELECT * FROM projects";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                projects.add(mapProject(rs));
            }

            return projects;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch projects", e);
        }
    }

    @Override
    public boolean updateProject(ProjectDTO project) {

        String sql = "UPDATE projects SET " +
                "project_name = ?, description = ?, employee_id = ? " +
                "WHERE project_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectName());
            ps.setString(2, project.getDescription());
            ps.setInt(3, project.getEmployeeId());
            ps.setInt(4, project.getProjectId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update project", e);
        }
    }

    @Override
    public boolean deleteProject(int projectId) {

        String sql = "DELETE FROM projects WHERE project_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete project", e);
        }
    }

    private ProjectDTO mapProject(ResultSet rs) throws SQLException {

        return new ProjectDTO(
                rs.getInt("project_id"),
                rs.getString("project_name"),
                rs.getString("description"),
                rs.getInt("employee_id")
        );
    }
}
