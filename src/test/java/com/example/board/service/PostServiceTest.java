package com.example.board.service;

import com.example.board.entity.Post;
import com.example.board.entity.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import com.example.board.service.exception.PostNotFoundException;
import com.example.board.service.exception.UnauthorizedPostAccessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class PostServiceTest {

    @Autowired
    private PostService postService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setUp() {
        postRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void createPostShouldSetLoginUserAsAuthor() {
        User user = createUser("alice");

        Post post = new Post();
        post.setTitle("Test Title");
        post.setContent("Test Content");

        Post savedPost = postService.createPost(post, user.getUsername());

        assertThat(savedPost.getId()).isNotNull();
        assertThat(savedPost.getUser()).isNotNull();
        assertThat(savedPost.getUser().getUsername()).isEqualTo("alice");
        assertThat(savedPost.getTitle()).isEqualTo("Test Title");
        assertThat(savedPost.getContent()).isEqualTo("Test Content");
    }

    @Test
    void createPostShouldThrowExceptionWhenUserDoesNotExist() {
        Post post = new Post();
        post.setTitle("Test Title");
        post.setContent("Test Content");

        assertThatThrownBy(() -> postService.createPost(post, "unknownUser"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("User not found");
    }

    @Test
    void findEditablePostShouldReturnPostWhenUserIsAuthor() {
        createUser("alice");
        Post post = createPost("alice", "Original Title", "Original Content");

        Post editablePost = postService.findEditablePost(post.getId(), "alice");

        assertThat(editablePost.getId()).isEqualTo(post.getId());
        assertThat(editablePost.getTitle()).isEqualTo("Original Title");
        assertThat(editablePost.getUser().getUsername()).isEqualTo("alice");
    }

    @Test
    void findEditablePostShouldThrowExceptionWhenPostDoesNotExist() {
        createUser("alice");

        assertThatThrownBy(() -> postService.findEditablePost(999L, "alice"))
                .isInstanceOf(PostNotFoundException.class);
    }

    @Test
    void findEditablePostShouldThrowExceptionWhenUserIsNotAuthor() {
        createUser("alice");
        createUser("bob");

        Post post = createPost("alice", "Original Title", "Original Content");

        assertThatThrownBy(() -> postService.findEditablePost(post.getId(), "bob"))
                .isInstanceOf(UnauthorizedPostAccessException.class)
                .hasMessageContaining("not authorized");
    }

    @Test
    void updatePostShouldUpdateTitleAndContentWhenUserIsAuthor() {
        createUser("alice");
        Post post = createPost("alice", "Original Title", "Original Content");

        Post updatedPost = new Post();
        updatedPost.setTitle("Updated Title");
        updatedPost.setContent("Updated Content");

        Post savedPost = postService.updatePost(post.getId(), updatedPost, "alice");

        assertThat(savedPost.getTitle()).isEqualTo("Updated Title");
        assertThat(savedPost.getContent()).isEqualTo("Updated Content");
        assertThat(savedPost.getUser().getUsername()).isEqualTo("alice");
    }

    @Test
    void updatePostShouldThrowExceptionWhenUserIsNotAuthor() {
        createUser("alice");
        createUser("bob");

        Post post = createPost("alice", "Original Title", "Original Content");

        Post updatedPost = new Post();
        updatedPost.setTitle("Hacked Title");
        updatedPost.setContent("Hacked Content");

        assertThatThrownBy(() -> postService.updatePost(post.getId(), updatedPost, "bob"))
                .isInstanceOf(UnauthorizedPostAccessException.class);

        Post savedPost = postRepository.findById(post.getId()).orElseThrow();
        assertThat(savedPost.getTitle()).isEqualTo("Original Title");
        assertThat(savedPost.getContent()).isEqualTo("Original Content");
    }

    @Test
    void deletePostShouldDeletePostWhenUserIsAuthor() {
        createUser("alice");
        Post post = createPost("alice", "Original Title", "Original Content");

        postService.deletePost(post.getId(), "alice");

        Optional<Post> deletedPost = postRepository.findById(post.getId());
        assertThat(deletedPost).isEmpty();
    }

    @Test
    void deletePostShouldThrowExceptionWhenUserIsNotAuthor() {
        createUser("alice");
        createUser("bob");

        Post post = createPost("alice", "Original Title", "Original Content");

        assertThatThrownBy(() -> postService.deletePost(post.getId(), "bob"))
                .isInstanceOf(UnauthorizedPostAccessException.class);

        Optional<Post> savedPost = postRepository.findById(post.getId());
        assertThat(savedPost).isPresent();
    }

    @Test
    void deletePostShouldThrowExceptionWhenPostDoesNotExist() {
        createUser("alice");

        assertThatThrownBy(() -> postService.deletePost(999L, "alice"))
                .isInstanceOf(PostNotFoundException.class);
    }

    private User createUser(String username) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("password");
        return userRepository.save(user);
    }

    private Post createPost(String username, String title, String content) {
        User user = userRepository.findByUsername(username)
                .orElseThrow();

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(user);

        return postRepository.save(post);
    }
}