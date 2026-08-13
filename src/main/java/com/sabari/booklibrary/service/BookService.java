package com.sabari.booklibrary.service;

import com.sabari.booklibrary.model.Book;
import com.sabari.booklibrary.repository
        .BookRepository;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Book getBookById(int id) {
        return bookRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Book not found!"));
    }

    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    public Book updateBook(
            int id, Book updatedBook) {
        Book existing = getBookById(id);
        existing.setTitle(
                updatedBook.getTitle());
        existing.setAuthor(
                updatedBook.getAuthor());
        existing.setDescription(
                updatedBook.getDescription());
        existing.setContent(
                updatedBook.getContent());
        return bookRepo.save(existing);
    }

    public void deleteBook(int id) {
        bookRepo.deleteById(id);
    }

    public List<Book> searchBooks(
            String keyword) {
        return bookRepo
                .findByTitleContaining(keyword);
    }
}
