package com.sabari.booklibrary.controller;

import com.sabari.booklibrary.model.Comment;
import com.sabari.booklibrary.service
        .CommentService;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Comment>> getComments(
            @PathVariable int bookId) {
        return ResponseEntity.ok(
                commentService
                        .getCommentsByBook(bookId));
    }

    @PostMapping
    public ResponseEntity<Comment> addComment(
            @RequestBody Map<String,Object> req) {
        int bookId = (int) req.get("bookId");
        int userId = (int) req.get("userId");
        String text = (String) req
                .get("commentText");
        return ResponseEntity.ok(
                commentService.addComment(
                        bookId, userId, text));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable int id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok("Deleted!");
    }
}
