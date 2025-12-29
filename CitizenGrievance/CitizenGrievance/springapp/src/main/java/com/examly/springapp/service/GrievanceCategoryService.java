package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.GrievanceCategory;

public interface GrievanceCategoryService {
  GrievanceCategory createGrievanceCategory(GrievanceCategory category);
  List<GrievanceCategory> getAllGrievanceCategories();
  GrievanceCategory getGrievanceCategoryById(Long id);
  GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category);
  void deleteGrievanceCategory(Long id);
  List<GrievanceCategory> searchGrievanceCategories(String keyword);
}
