package com.sabari.booklibrary.service;

import com.sabari.booklibrary.model.*;
import com.sabari.booklibrary.repository.*;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepo;

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private UserRepository userRepo;

    public List<Comment> getCommentsByBook(
            int bookId) {
        return commentRepo
                .findByBookBookId(bookId);
    }

    public Comment addComment(
            int bookId,
            int userId,
            String commentText) {

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Book not found!"));

        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found!"));

        Comment comment = new Comment();
        comment.setBook(book);
        comment.setUser(user);
        comment.setCommentText(commentText);
        return commentRepo.save(comment);
    }

    public void deleteComment(int id) {
        commentRepo.deleteById(id);
    }
}
