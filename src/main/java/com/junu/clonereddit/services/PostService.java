package com.junu.clonereddit.services;

import com.junu.clonereddit.dto.PostCreateRequest;
import com.junu.clonereddit.dto.PostResponse;
import com.junu.clonereddit.dto.PostUpdateRequest;
import com.junu.clonereddit.exception.PostNotFoundException;
import com.junu.clonereddit.exception.UnauthorizedException;
import com.junu.clonereddit.model.Post;
import com.junu.clonereddit.model.PostRepo;
import com.junu.clonereddit.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepo postRepo;

    public PostService(PostRepo postRepo) {
        this.postRepo = postRepo;
    }

    /**
     * Create a new post for the given user.
     */
    public PostResponse createPost(PostCreateRequest request, User user) {
        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContents(request.getContents());
        post.setUser(user);

        Post savedPost = postRepo.save(post);
        return PostResponse.fromPost(savedPost);
    }

    /**
     * Get all posts with pagination (newest first).
     */
    public Page<PostResponse> getAllPosts(Pageable pageable) {
        return postRepo.findAllByOrderByCreatedAtDesc(pageable)
                .map(PostResponse::fromPost);
    }

    /**
     * Get a single post by ID.
     */
    public PostResponse getPostById(Long id) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        return PostResponse.fromPost(post);
    }

    /**
     * Get all posts by a specific user.
     */
    public Page<PostResponse> getPostsByUserId(Long userId, Pageable pageable) {
        return postRepo.findByUserId(userId, pageable)
                .map(PostResponse::fromPost);
    }

    /**
     * Update an existing post (only by the owner).
     */
    public PostResponse updatePost(Long id, PostUpdateRequest request, User currentUser) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));

        // Check authorization
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("You can only edit your own posts");
        }

        // Update fields if provided
        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            post.setTitle(request.getTitle());
        }
        if (request.getContents() != null && !request.getContents().isBlank()) {
            post.setContents(request.getContents());
        }

        Post updatedPost = postRepo.save(post);
        return PostResponse.fromPost(updatedPost);
    }

    /**
     * Delete a post (only by the owner).
     */
    public void deletePost(Long id, User currentUser) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));

        // Check authorization
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("You can only delete your own posts");
        }

        postRepo.delete(post);
    }
}
