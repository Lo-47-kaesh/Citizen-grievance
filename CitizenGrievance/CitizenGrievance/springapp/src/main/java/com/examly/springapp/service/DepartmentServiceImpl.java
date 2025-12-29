package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
  
  @Autowired
  private DepartmentRepository departmentRepository;
  
  @Override
  public Department createDepartment(Department department) {
    return departmentRepository.save(department);
  }
  
  @Override
  public List<Department> getAllDepartments() {
    return departmentRepository.findAll();
  }
  
  @Override
  public Department getDepartmentById(Long id) {
    return departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
  }
  
  @Override
  public Department updateDepartment(Long id, Department department) {
    Department existing = getDepartmentById(id);
    if (department.getDepartmentName() != null) existing.setDepartmentName(department.getDepartmentName());
    if (department.getContactEmail() != null) existing.setContactEmail(department.getContactEmail());
    if (department.getContactPhone() != null) existing.setContactPhone(department.getContactPhone());
    return departmentRepository.save(existing);
  }
  
  @Override
  public void deleteDepartment(Long id) {
    departmentRepository.deleteById(id);
  }
  
  @Override
  public Page<Department> getDepartmentsPaginated(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return departmentRepository.findAll(pageable);
  }
}
