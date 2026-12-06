
package com.employee.dao;

import com.employee.dto.EmployeeDTO;
import java.util.List;

public interface EmployeeDAO {

    boolean addEmployee(EmployeeDTO employee);

    EmployeeDTO getEmployeeById(int employeeId);

    List<EmployeeDTO> getAllEmployees();

    boolean updateEmployee(EmployeeDTO employee);

    boolean deleteEmployee(int employeeId);
}
