package com.example.board.service;

import com.example.board.entity.Post;
import com.example.board.entity.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import com.example.board.service.exception.PostNotFoundException;
import com.example.board.service.exception.UnauthorizedPostAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public List<Post> findAllPosts() {
        return postRepository.findAll();
    }

    public Page<Post> findAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    public Page<Post> searchPosts(String keyword, Pageable pageable) {
        return postRepository
                .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrUserUsernameContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword,
                        pageable
                );
    }

    public Post createPost(Post post, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        post.setUser(user);
        return postRepository.save(post);
    }

    public Post findEditablePost(Long id, String username) {
        Post post = postRepository.findById(id)
                .orElseThrow(PostNotFoundException::new);

        if (post.getUser() == null || !post.getUser().getUsername().equals(username)) {
            throw new UnauthorizedPostAccessException("You are not authorized to edit this post.");
        }

        return post;
    }

    public Post updatePost(Long id, Post updatedPost, String username) {
        Post existingPost = findEditablePost(id, username);

        existingPost.setTitle(updatedPost.getTitle());
        existingPost.setContent(updatedPost.getContent());

        return postRepository.save(existingPost);
    }

    public void deletePost(Long id, String username) {
        Post post = postRepository.findById(id)
                .orElseThrow(PostNotFoundException::new);

        if (post.getUser() == null || !post.getUser().getUsername().equals(username)) {
            throw new UnauthorizedPostAccessException("You are not authorized to delete this post.");
        }

        postRepository.delete(post);
    }
}