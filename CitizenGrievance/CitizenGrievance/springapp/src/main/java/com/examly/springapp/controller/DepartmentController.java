package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
  
  @Autowired
  private DepartmentService departmentService;
  
  @PostMapping
  public ResponseEntity<Department> createDepartment(@RequestBody Department department) {
    Department newDepartment = departmentService.createDepartment(department);
    return ResponseEntity.status(201).body(newDepartment);
  }
  
  @GetMapping
  public ResponseEntity<List<Department>> getAllDepartments() {
    List<Department> departments = departmentService.getAllDepartments();
    return ResponseEntity.ok(departments);
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
    Department department = departmentService.getDepartmentById(id);
    return ResponseEntity.ok(department);
  }
  
  @PutMapping("/{id}")
  public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody Department department) {
    Department updated = departmentService.updateDepartment(id, department);
    return ResponseEntity.ok(updated);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
    departmentService.deleteDepartment(id);
    return ResponseEntity.ok("Department deleted successfully");
  }
  
  @GetMapping("/page/{page}/{size}")
  public ResponseEntity<Page<Department>> getDepartmentsPaginated(@PathVariable int page, @PathVariable int size) {
    Page<Department> departments = departmentService.getDepartmentsPaginated(page, size);
    return ResponseEntity.ok(departments);
  }
}

