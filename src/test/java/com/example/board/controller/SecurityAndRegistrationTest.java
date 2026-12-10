package com.example.board.controller;

import com.example.board.entity.Post;
import com.example.board.entity.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityAndRegistrationTest {

    @Autowired
    private MockMvc mockMvc;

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
    void duplicateUsernameShouldNotBeRegistered() throws Exception {
        User existingUser = new User();
        existingUser.setUsername("alice");
        existingUser.setPassword("password");
        userRepository.save(existingUser);

        mockMvc.perform(post("/register")
                        .with(csrf())
                        .param("username", "alice")
                        .param("password", "newPassword"))
                .andExpect(status().isOk())
                .andExpect(view().name("register"))
                .andExpect(model().attributeHasFieldErrors("user", "username"))
                .andExpect(content().string(containsString("Username already exists")))
                .andExpect(content().string(not(containsString("newPassword"))));

        assertThat(userRepository.findAll()).hasSize(1);
    }

    @Test
    void blankCredentialsShouldShowFieldErrors() throws Exception {
        mockMvc.perform(post("/register").with(csrf())
                        .param("username", " ").param("password", " "))
                .andExpect(status().isOk())
                .andExpect(model().attributeHasFieldErrors("user", "username", "password"))
                .andExpect(content().string(containsString("Username is required")))
                .andExpect(content().string(containsString("Password is required")));

        assertThat(userRepository.count()).isZero();
    }

    @Test
    void passwordLengthLimitShouldUseUtf8Bytes() throws Exception {
        mockMvc.perform(post("/register").with(csrf())
                        .param("username", "alice").param("password", "あ".repeat(25)))
                .andExpect(model().attributeHasFieldErrors("user", "password"));
        assertThat(userRepository.count()).isZero();

        mockMvc.perform(post("/register").with(csrf())
                        .param("username", "alice").param("password", "あ".repeat(24)))
                .andExpect(redirectedUrl("/login"));
        assertThat(userRepository.findByUsername("alice")).isPresent();
    }

    @Test
    @WithMockUser(username = "alice")
    void authorShouldBeAbleToCreateAndUpdatePost() throws Exception {
        User author = new User();
        author.setUsername("alice");
        author.setPassword("password");
        userRepository.save(author);

        mockMvc.perform(post("/posts").with(csrf())
                        .param("title", "First title").param("content", "First draft"))
                .andExpect(redirectedUrl("/"));
        Post created = postRepository.findAll().get(0);
        assertThat(created.getUser().getId()).isEqualTo(author.getId());

        mockMvc.perform(post("/posts/update/" + created.getId()).with(csrf())
                        .param("title", "Edited title").param("content", "Second draft"))
                .andExpect(redirectedUrl("/"));
        Post updated = postRepository.findById(created.getId()).orElseThrow();
        assertThat(updated.getTitle()).isEqualTo("Edited title");
        assertThat(updated.getContent()).isEqualTo("Second draft");
        assertThat(updated.getUser().getId()).isEqualTo(author.getId());
    }

    @Test
    @WithMockUser(username = "bob")
    void otherUserShouldNotAccessEditFormDirectly() throws Exception {
        Post post = createPostOwnedBy("alice", "Original Title", "Original Content");

        mockMvc.perform(get("/posts/" + post.getId() + "/edit"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("errorMessage", "You are not authorized to edit this post."));
    }

    @Test
    @WithMockUser(username = "bob")
    void otherUserShouldNotUpdatePostDirectly() throws Exception {
        Post post = createPostOwnedBy("alice", "Original Title", "Original Content");

        mockMvc.perform(post("/posts/update/" + post.getId())
                        .with(csrf())
                        .param("title", "Hacked Title")
                        .param("content", "Hacked Content"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("errorMessage", "You are not authorized to update this post."));

        Post savedPost = postRepository.findById(post.getId()).orElseThrow();

        assertThat(savedPost.getTitle()).isEqualTo("Original Title");
        assertThat(savedPost.getContent()).isEqualTo("Original Content");
    }

    @Test
    @WithMockUser(username = "bob")
    void otherUserShouldNotDeletePostDirectly() throws Exception {
        Post post = createPostOwnedBy("alice", "Original Title", "Original Content");

        mockMvc.perform(post("/posts/" + post.getId() + "/delete")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("errorMessage", "You are not authorized to delete this post."));

        Optional<Post> savedPost = postRepository.findById(post.getId());

        assertThat(savedPost).isPresent();
    }

    @Test
    void unauthenticatedUserShouldNotAccessCreatePostPage() throws Exception {
        mockMvc.perform(get("/posts/new"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    private Post createPostOwnedBy(String username, String title, String content) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("password");
        User savedUser = userRepository.save(user);

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(savedUser);

        return postRepository.save(post);
    }
}