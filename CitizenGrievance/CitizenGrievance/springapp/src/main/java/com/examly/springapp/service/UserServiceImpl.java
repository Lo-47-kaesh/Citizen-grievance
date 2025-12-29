package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
  
  @Autowired
  private UserRepository userRepository;
  
  @Override
  public User createUser(User user) {
    return userRepository.save(user);
  }
  
  @Override
  public List<User> getAllUsers() {
    return userRepository.findAll();
  }
  
  @Override
  public User updateUser(Long id, User user) {
    User existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    if (user.getUsername() != null) existingUser.setUsername(user.getUsername());
    if (user.getEmail() != null) existingUser.setEmail(user.getEmail());
    if (user.getRole() != null) existingUser.setRole(user.getRole());
    if (user.getPhoneNumber() != null) existingUser.setPhoneNumber(user.getPhoneNumber());
    return userRepository.save(existingUser);
  }
  
  @Override
  public void deleteUser(Long id) {
    userRepository.deleteById(id);
  }
  
  @Override
  public User getUserById(Long id) {
    return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
  }
}
