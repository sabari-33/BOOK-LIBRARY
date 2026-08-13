package com.sabari.booklibrary.repository;

import com.sabari.booklibrary.model.Writing;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WritingRepository
        extends JpaRepository<Writing, Integer> {
    List<Writing> findByUserUserId(int userId);
}
