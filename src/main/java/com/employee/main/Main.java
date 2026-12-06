
package com.employee.main;

import com.employee.dataseeder.DataSeeder;

import com.employee.service.DepartmentService;
import com.employee.service.DepartmentServiceImpl;

import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;

import com.employee.service.ProjectService;
import com.employee.service.ProjectServiceImpl;

// Main file - Implementing all the packages and files
// Connecting with jenkins - automatic deployment CI and CD - Docker
public class Main {

    public static void main(String[] args) {

        try {

            System.out.println("================================");
            System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("================================");

            // Seed sample data if database is empty
            DataSeeder seeder = new DataSeeder();
            seeder.seedIfEmpty();

            // Initialize services
            DepartmentService departmentService =
                    new DepartmentServiceImpl();

            EmployeeService employeeService =
                    new EmployeeServiceImpl();

            ProjectService projectService =
                    new ProjectServiceImpl();

            // Display departments
            System.out.println("\n========== DEPARTMENTS ==========");

            departmentService.getAllDepartments()
                    .forEach(System.out::println);

            // Display employees
            System.out.println("\n========== EMPLOYEES ==========");

            employeeService.getAllEmployees()
                    .forEach(System.out::println);

            // Display projects
            System.out.println("\n========== PROJECTS ==========");

            projectService.getAllProjects()
                    .forEach(System.out::println);

            System.out.println("\nApplication executed successfully.");

        } catch (Exception e) {

            System.err.println(
                    "Application failed: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
