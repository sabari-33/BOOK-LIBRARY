package com.sabari.booklibrary.controller;

import com.sabari.booklibrary.model.Writing;
import com.sabari.booklibrary.service
        .WritingService;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/writings")
@CrossOrigin(origins = "*")
public class WritingController {

    @Autowired
    private WritingService writingService;

    @GetMapping
    public ResponseEntity<List<Writing>> getAll() {
        return ResponseEntity.ok(
                writingService.getAllWritings());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Writing>> getByUser(
            @PathVariable int userId) {
        return ResponseEntity.ok(
                writingService
                        .getWritingsByUser(userId));
    }

    @PostMapping
    public ResponseEntity<Writing> add(
            @RequestBody Map<String,Object> req) {
        int userId = (int) req.get("userId");
        String title = (String) req.get("title");
        String content = (String) req
                .get("content");
        return ResponseEntity.ok(
                writingService.addWriting(
                        userId, title, content));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable int id) {
        writingService.deleteWriting(id);
        return ResponseEntity.ok("Deleted!");
    }
}
