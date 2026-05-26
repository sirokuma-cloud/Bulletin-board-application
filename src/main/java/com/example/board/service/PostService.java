package com.example.board.service;

import com.example.board.entity.Post;
import com.example.board.entity.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import com.example.board.service.exception.PostNotFoundException;
import com.example.board.service.exception.UnauthorizedPostAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public void createPost(Post post, String username) {
        User user = findUserByUsername(username);
        post.setUser(user);
        postRepository.save(post);
    }

    public Post findEditablePost(Long postId, String username) {
        Post post = findPostById(postId);
        validateOwner(post, username, "You are not authorized to edit this post.");
        return post;
    }

    @Transactional
    public void updatePost(Long postId, Post updatedPost, String username) {
        Post post = findPostById(postId);
        validateOwner(post, username, "You are not authorized to update this post.");

        post.setTitle(updatedPost.getTitle());
        post.setContent(updatedPost.getContent());

        postRepository.save(post);
    }

    @Transactional
    public void deletePost(Long postId, String username) {
        Post post = findPostById(postId);
        validateOwner(post, username, "You are not authorized to delete this post.");

        postRepository.delete(post);
    }

    private Post findPostById(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(PostNotFoundException::new);
    }

    private User findUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow();
    }

    private void validateOwner(Post post, String username, String errorMessage) {
        if (post.getUser() == null || !post.getUser().getUsername().equals(username)) {
            throw new UnauthorizedPostAccessException(errorMessage);
        }
    }
}