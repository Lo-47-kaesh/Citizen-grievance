package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {
  
  @Autowired
  private GrievanceCategoryRepository grievanceCategoryRepository;
  
  @Override
  public GrievanceCategory createGrievanceCategory(GrievanceCategory category) {
    return grievanceCategoryRepository.save(category);
  }
  
  @Override
  public List<GrievanceCategory> getAllGrievanceCategories() {
    return grievanceCategoryRepository.findAll();
  }
  
  @Override
  public GrievanceCategory getGrievanceCategoryById(Long id) {
    return grievanceCategoryRepository.findById(id).orElseThrow(() -> new RuntimeException("GrievanceCategory not found"));
  }
  
  @Override
  public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category) {
    GrievanceCategory existing = getGrievanceCategoryById(id);
    if (category.getCategoryName() != null) existing.setCategoryName(category.getCategoryName());
    if (category.getDescription() != null) existing.setDescription(category.getDescription());
    return grievanceCategoryRepository.save(existing);
  }
  
  @Override
  public void deleteGrievanceCategory(Long id) {
    grievanceCategoryRepository.deleteById(id);
  }
  
  @Override
  public List<GrievanceCategory> searchGrievanceCategories(String keyword) {
    return grievanceCategoryRepository.findAll().stream()
      .filter(category -> category.getCategoryName().toLowerCase().contains(keyword.toLowerCase()) ||
               category.getDescription().toLowerCase().contains(keyword.toLowerCase()))
      .toList();
  }
}
