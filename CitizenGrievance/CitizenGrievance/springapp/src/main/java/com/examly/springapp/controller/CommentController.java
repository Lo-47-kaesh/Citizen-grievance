package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
  
  @Autowired
  private CommentService commentService;
  
  @PostMapping
  public ResponseEntity<Comment> createComment(@RequestBody Comment comment) {
    Comment newComment = commentService.createComment(comment);
    return ResponseEntity.status(201).body(newComment);
  }
  
  @GetMapping
  public ResponseEntity<List<Comment>> getAllComments() {
    List<Comment> comments = commentService.getAllComments();
    return ResponseEntity.ok(comments);
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
    Comment comment = commentService.getCommentById(id);
    return ResponseEntity.ok(comment);
  }
  
  @PutMapping("/{id}")
  public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
    Comment updated = commentService.updateComment(id, comment);
    return ResponseEntity.ok(updated);
  }
  
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteComment(@PathVariable Long id) {
    commentService.deleteComment(id);
    return ResponseEntity.ok("Comment deleted successfully");
  }
}

