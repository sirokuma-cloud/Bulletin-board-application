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

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "testuser")
class PostSearchAndPaginationTest {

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
    void searchShouldFindPostByTitle() throws Exception {
        createPost("alice", "Spring Search Title", "This is content.");
        createPost("bob", "Other Title", "This should not be matched.");

        mockMvc.perform(get("/")
                        .param("keyword", "Spring"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("keyword", "Spring"))
                .andExpect(content().string(containsString("Spring Search Title")));
    }

    @Test
    void searchShouldFindPostByContent() throws Exception {
        createPost("alice", "Normal Title", "This content includes Docker.");
        createPost("bob", "Other Title", "This should not be matched.");

        mockMvc.perform(get("/")
                        .param("keyword", "Docker"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("keyword", "Docker"))
                .andExpect(content().string(containsString("This content includes Docker.")));
    }

    @Test
    void searchShouldFindPostByUsername() throws Exception {
        createPost("alice", "Travel notes", "A weekend in Kyoto.");
        createPost("bob", "Bob Post", "This is Bob content.");

        mockMvc.perform(get("/")
                        .param("keyword", "alice"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("keyword", "alice"))
                .andExpect(model().attribute("totalItems", 1L))
                .andExpect(content().string(containsString("Travel notes")))
                .andExpect(content().string(not(containsString("Bob Post"))));
    }

    @Test
    void paginationShouldLimitPostsToFivePerPage() throws Exception {
        for (int i = 1; i <= 6; i++) {
            createPost("alice", "Post " + i, "Content " + i);
        }

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("currentPage", 0))
                .andExpect(model().attribute("totalPages", 2))
                .andExpect(model().attribute("totalItems", 6L))
                .andExpect(model().attribute("posts", hasSize(5)));
    }

    @Test
    void paginationShouldShowSecondPage() throws Exception {
        for (int i = 1; i <= 6; i++) {
            createPost("alice", "Post " + i, "Content " + i);
        }

        mockMvc.perform(get("/")
                        .param("page", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("currentPage", 1))
                .andExpect(model().attribute("totalPages", 2))
                .andExpect(model().attribute("totalItems", 6L))
                .andExpect(model().attribute("posts", hasSize(1)));
    }

    @Test
    void negativePageNumberShouldBeHandledAsFirstPage() throws Exception {
        for (int i = 1; i <= 6; i++) {
            createPost("alice", "Post " + i, "Content " + i);
        }

        mockMvc.perform(get("/")
                        .param("page", "-1"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("currentPage", 0))
                .andExpect(model().attribute("posts", hasSize(5)));
    }

    @Test
    void removedLastPageShouldRedirectToLastRemainingPage() throws Exception {
        Post oldest = createPost("alice", "Oldest post", "Content");
        for (int i = 1; i <= 10; i++) {
            createPost("alice", "Post " + i, "Content");
        }
        postRepository.delete(oldest);

        mockMvc.perform(get("/").param("page", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/?page=1"));

        mockMvc.perform(get("/").param("page", "1"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("posts", hasSize(5)))
                .andExpect(content().string(containsString("Post 1")));
    }

    @Test
    void outOfRangeSearchShouldPreserveKeywordAndUseFilteredPageCount() throws Exception {
        createPost("alice", "C++ & Java", "Language notes");
        for (int i = 1; i <= 5; i++) {
            createPost("bob", "Other " + i, "Unrelated");
        }

        mockMvc.perform(get("/").param("keyword", "C++ & Java")
                        .param("page", String.valueOf(Integer.MAX_VALUE)))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/?page=0&keyword=C%2B%2B%20%26%20Java"));

        mockMvc.perform(get("/").param("keyword", "C++ & Java").param("page", "0"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("totalItems", 1L))
                .andExpect(model().attribute("posts", hasSize(1)));
    }

    @Test
    void emptyBoardShouldShowEmptyMessageOnFirstPage() throws Exception {
        mockMvc.perform(get("/").param("page", "1"))
                .andExpect(redirectedUrl("/?page=0"));

        mockMvc.perform(get("/").param("page", "0"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No posts yet.")));
    }

    @Test
    void emptySearchShouldShowSearchMessageOnFirstPage() throws Exception {
        createPost("alice", "Travel notes", "Kyoto");

        mockMvc.perform(get("/").param("keyword", "Osaka").param("page", "1"))
                .andExpect(redirectedUrl("/?page=0&keyword=Osaka"));

        mockMvc.perform(get("/").param("keyword", "Osaka").param("page", "0"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("No posts matched your search.")));
    }

    private Post createPost(String username, String title, String content) {
        User user = userRepository.findByUsername(username)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setUsername(username);
                    newUser.setPassword("password");
                    return userRepository.save(newUser);
                });

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(user);

        return postRepository.save(post);
    }
}