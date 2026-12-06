
package com.employee.service;

import com.employee.dto.EmployeeDTO;
import java.util.List;

public interface EmployeeService {

    boolean addEmployee(EmployeeDTO employee);

    EmployeeDTO getEmployeeById(int employeeId);

    List<EmployeeDTO> getAllEmployees();

    boolean updateEmployee(EmployeeDTO employee);

    boolean deleteEmployee(int employeeId);
}
