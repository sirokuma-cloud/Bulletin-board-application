package com.example.board.controller;

import com.example.board.entity.Post;
import com.example.board.entity.User;
import com.example.board.repository.PostRepository;
import com.example.board.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.Optional;

@Controller
public class PostController {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostController(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    // 投稿一覧表示
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "index";
    }

    // 投稿作成フォーム表示
    @GetMapping("/posts/new")
    public String showCreateForm(Model model) {
        model.addAttribute("post", new Post());
        return "createPost";
    }

    // 投稿保存
    @PostMapping("/posts")
    public String createPost(
            @Valid @ModelAttribute("post") Post post,
            BindingResult bindingResult,
            Principal principal
    ) {
        if (bindingResult.hasErrors()) {
            return "createPost";
        }

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow();

        post.setUser(user);
        postRepository.save(post);

        return "redirect:/";
    }

    // 編集フォーム表示
    @GetMapping("/posts/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model,
            Principal principal,
            RedirectAttributes redirectAttributes
    ) {
        Optional<Post> optionalPost = postRepository.findById(id);

        if (optionalPost.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "The post was not found.");
            return "redirect:/";
        }

        Post post = optionalPost.get();

        if (post.getUser() == null || !post.getUser().getUsername().equals(principal.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "You are not authorized to edit this post.");
            return "redirect:/";
        }

        model.addAttribute("post", post);
        return "editPost";
    }

    // 投稿更新
    @PostMapping("/posts/update/{id}")
    public String updatePost(
            @PathVariable Long id,
            @Valid @ModelAttribute("post") Post updatedPost,
            BindingResult bindingResult,
            Principal principal,
            RedirectAttributes redirectAttributes
    ) {
        Optional<Post> optionalPost = postRepository.findById(id);

        if (optionalPost.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "The post was not found.");
            return "redirect:/";
        }

        Post post = optionalPost.get();

        if (post.getUser() == null || !post.getUser().getUsername().equals(principal.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "You are not authorized to update this post.");
            return "redirect:/";
        }

        if (bindingResult.hasErrors()) {
            updatedPost.setId(id);
            updatedPost.setUser(post.getUser());
            return "editPost";
        }

        post.setTitle(updatedPost.getTitle());
        post.setContent(updatedPost.getContent());
        postRepository.save(post);

        redirectAttributes.addFlashAttribute("successMessage", "Post updated successfully.");
        return "redirect:/";
    }

    // 投稿削除
    @PostMapping("/posts/delete/{id}")
    public String deletePost(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirectAttributes
    ) {
        Optional<Post> optionalPost = postRepository.findById(id);

        if (optionalPost.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "The post was not found.");
            return "redirect:/";
        }

        Post post = optionalPost.get();

        if (post.getUser() == null || !post.getUser().getUsername().equals(principal.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "You are not authorized to delete this post.");
            return "redirect:/";
        }

        postRepository.delete(post);
        redirectAttributes.addFlashAttribute("successMessage", "Post deleted successfully.");

        return "redirect:/";
    }
}