package com.junu.clonereddit.model;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post, Long> {

    /**
     * Find all posts by user ID with pagination.
     */
    Page<Post> findByUserId(Long userId, Pageable pageable);

    /**
     * Find all posts ordered by creation date (newest first) with pagination.
     */
    Page<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
