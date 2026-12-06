
package com.employee.dao;

import com.employee.dto.DepartmentDTO;
import java.util.List;

public interface DepartmentDAO {

    boolean addDepartment(DepartmentDTO department);

    DepartmentDTO getDepartmentById(int departmentId);

    List<DepartmentDTO> getAllDepartments();

    boolean updateDepartment(DepartmentDTO department);

    boolean deleteDepartment(int departmentId);
}
