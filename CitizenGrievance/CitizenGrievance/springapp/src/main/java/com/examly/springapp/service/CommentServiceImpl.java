package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService {
  
  @Autowired
  private CommentRepository commentRepository;
  
  @Override
  public Comment createComment(Comment comment) {
    return commentRepository.save(comment);
  }
  
  @Override
  public List<Comment> getAllComments() {
    return commentRepository.findAll();
  }
  
  @Override
  public Comment getCommentById(Long id) {
    return commentRepository.findById(id).orElseThrow(() -> new RuntimeException("Comment not found"));
  }
  
  @Override
  public Comment updateComment(Long id, Comment comment) {
    Comment existing = getCommentById(id);
    if (comment.getContent() != null) existing.setContent(comment.getContent());
    if (comment.getIsInternal() != null) existing.setIsInternal(comment.getIsInternal());
    return commentRepository.save(existing);
  }
  
  @Override
  public void deleteComment(Long id) {
    commentRepository.deleteById(id);
  }
}
