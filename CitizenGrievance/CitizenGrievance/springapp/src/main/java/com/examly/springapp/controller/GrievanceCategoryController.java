package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService grievanceCategoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> createGrievanceCategory(@RequestBody GrievanceCategory grievanceCategory) {
        GrievanceCategory saved = grievanceCategoryService.createGrievanceCategory(grievanceCategory);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllGrievanceCategories() {
        return ResponseEntity.ok(grievanceCategoryService.getAllGrievanceCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(grievanceCategoryService.getGrievanceCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(@PathVariable Long id, @RequestBody GrievanceCategory grievanceCategory) {
        return ResponseEntity.ok(grievanceCategoryService.updateGrievanceCategory(id, grievanceCategory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGrievanceCategory(@PathVariable Long id) {
        grievanceCategoryService.deleteGrievanceCategory(id);
        return ResponseEntity.ok("GrievanceCategory deleted successfully");
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(@PathVariable String keyword) {
        return ResponseEntity.ok(grievanceCategoryService.searchGrievanceCategories(keyword));
    }
}