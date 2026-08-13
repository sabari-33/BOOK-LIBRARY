package com.sabari.booklibrary.service;

import com.sabari.booklibrary.model.*;
import com.sabari.booklibrary.repository.*;
import org.springframework.beans.factory.annotation
        .Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WritingService {

    @Autowired
    private WritingRepository writingRepo;

    @Autowired
    private UserRepository userRepo;

    public List<Writing> getAllWritings() {
        return writingRepo.findAll();
    }

    public List<Writing> getWritingsByUser(
            int userId) {
        return writingRepo
                .findByUserUserId(userId);
    }

    public Writing getWritingById(int id) {
        return writingRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Writing not found!"));
    }

    public Writing addWriting(
            int userId,
            String title,
            String content) {

        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found!"));

        Writing writing = new Writing();
        writing.setUser(user);
        writing.setTitle(title);
        writing.setContent(content);
        return writingRepo.save(writing);
    }

    public void deleteWriting(int id) {
        writingRepo.deleteById(id);
    }
}
