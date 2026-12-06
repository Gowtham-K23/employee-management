
package com.employee.service;

import com.employee.dto.DepartmentDTO;
import java.util.List;

public interface DepartmentService {

    boolean addDepartment(DepartmentDTO department);

    DepartmentDTO getDepartmentById(int departmentId);

    List<DepartmentDTO> getAllDepartments();

    boolean updateDepartment(DepartmentDTO department);

    boolean deleteDepartment(int departmentId);
}
