
package com.employee.dataseeder;

import com.employee.dto.DepartmentDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.dto.ProjectDTO;

import com.employee.service.DepartmentService;
import com.employee.service.DepartmentServiceImpl;

import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;

import com.employee.service.ProjectService;
import com.employee.service.ProjectServiceImpl;

import java.util.List;

public class DataSeeder {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;
    private final ProjectService projectService;

    public DataSeeder() {
        this.departmentService = new DepartmentServiceImpl();
        this.employeeService = new EmployeeServiceImpl();
        this.projectService = new ProjectServiceImpl();
    }

    public void seedIfEmpty() {

        List<DepartmentDTO> departments =
                departmentService.getAllDepartments();

        List<EmployeeDTO> employees =
                employeeService.getAllEmployees();

        List<ProjectDTO> projects =
                projectService.getAllProjects();

        if (!departments.isEmpty()
                || !employees.isEmpty()
                || !projects.isEmpty()) {

            System.out.println("Existing data found.");
            System.out.println("Data seeding skipped.");
            return;
        }

        System.out.println("Database is empty. Seeding data...");

        // Insert departments
        departmentService.addDepartment(
                new DepartmentDTO(0, "IT", "Chennai"));

        departmentService.addDepartment(
                new DepartmentDTO(0, "HR", "Bangalore"));

        departmentService.addDepartment(
                new DepartmentDTO(0, "Finance", "Madurai"));

        departmentService.addDepartment(
                new DepartmentDTO(0, "Development", "Coimbatore"));

        // Retrieve generated department IDs
        int itId = findDepartmentId("IT");
        int hrId = findDepartmentId("HR");
        int financeId = findDepartmentId("Finance");
        int developmentId = findDepartmentId("Development");

        // Insert employees
        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Gowtham", "K",
                        "gowtham@example.com", 50000, itId));

        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Arun", "Kumar",
                        "arun@example.com", 45000, developmentId));

        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Priya", "S",
                        "priya@example.com", 40000, hrId));

        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Rahul", "M",
                        "rahul@example.com", 42000, financeId));

        employeeService.addEmployee(
                new EmployeeDTO(
                        0, "Vijay", "R",
                        "vijay@example.com", 48000, itId));

        // Retrieve generated employee IDs
        int gowthamId = findEmployeeId("gowtham@example.com");
        int arunId = findEmployeeId("arun@example.com");
        int priyaId = findEmployeeId("priya@example.com");
        int rahulId = findEmployeeId("rahul@example.com");
        int vijayId = findEmployeeId("vijay@example.com");

        // Insert projects
        projectService.addProject(
                new ProjectDTO(
                        0, "Employee Portal",
                        "Employee management application", gowthamId));

        projectService.addProject(
                new ProjectDTO(
                        0, "Banking System",
                        "Banking transaction application", arunId));

        projectService.addProject(
                new ProjectDTO(
                        0, "Recruitment Portal",
                        "Employee recruitment application", priyaId));

        projectService.addProject(
                new ProjectDTO(
                        0, "Finance Tracker",
                        "Financial tracking application", rahulId));

        projectService.addProject(
                new ProjectDTO(
                        0, "Inventory System",
                        "Inventory management application", vijayId));

        System.out.println("Sample data inserted successfully.");
    }

    private int findDepartmentId(String name) {

        return departmentService.getAllDepartments()
                .stream()
                .filter(d -> d.getDepartmentName().equals(name))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Department not found: " + name))
                .getDepartmentId();
    }

    private int findEmployeeId(String email) {

        return employeeService.getAllEmployees()
                .stream()
                .filter(e -> e.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Employee not found: " + email))
                .getEmployeeId();
    }
}
