package com.sabari.booklibrary.repository;

import com.sabari.booklibrary.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository
        extends JpaRepository<Comment, Integer> {
    List<Comment> findByBookBookId(int bookId);
}
