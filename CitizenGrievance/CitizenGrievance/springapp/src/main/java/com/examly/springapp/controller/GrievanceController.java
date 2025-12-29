package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        Grievance newGrievance = grievanceService.createGrievance(grievance);
        return new ResponseEntity<>(newGrievance, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceService.getAllGrievances();
        if (grievances.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(grievances);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        try {
            Grievance grievance = grievanceService.getGrievanceById(id);
            return ResponseEntity.ok(grievance.toString());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Grievance not found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id, @RequestBody Grievance grievance) {
        Grievance updatedGrievance = grievanceService.updateGrievance(id, grievance);
        return ResponseEntity.ok(updatedGrievance);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGrievance(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.ok("Grievance deleted successfully");
    }
}