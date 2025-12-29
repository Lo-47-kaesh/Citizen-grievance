package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.Department;

public interface DepartmentService {
  Department createDepartment(Department department);
  List<Department> getAllDepartments();
  Department getDepartmentById(Long id);
  Department updateDepartment(Long id, Department department);
  void deleteDepartment(Long id);
  Page<Department> getDepartmentsPaginated(int page, int size);
}
