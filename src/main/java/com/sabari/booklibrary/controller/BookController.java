package com.sabari.booklibrary.controller;

import com.sabari.booklibrary.model.Book;
import com.sabari.booklibrary.service.BookService;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getAll() {
        return ResponseEntity.ok(
                bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(
            @PathVariable int id) {
        return ResponseEntity.ok(
                bookService.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<Book> addBook(
            @RequestBody Book book) {
        return ResponseEntity.ok(
                bookService.addBook(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable int id,
            @RequestBody Book book) {
        return ResponseEntity.ok(
                bookService.updateBook(id, book));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(
            @PathVariable int id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted!");
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> search(
            @RequestParam String keyword) {
        return ResponseEntity.ok(
                bookService.searchBooks(keyword));
    }
}
