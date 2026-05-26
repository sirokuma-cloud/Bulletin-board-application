package com.example.board.controller;

import com.example.board.entity.Post;
import com.example.board.service.PostService;
import com.example.board.service.exception.PostNotFoundException;
import com.example.board.service.exception.UnauthorizedPostAccessException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // 投稿一覧表示
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", postService.findAllPosts());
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

        postService.createPost(post, principal.getName());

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
        try {
            Post post = postService.findEditablePost(id, principal.getName());
            model.addAttribute("post", post);
            return "editPost";
        } catch (PostNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/";
        } catch (UnauthorizedPostAccessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/";
        }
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
        try {
            Post existingPost = postService.findEditablePost(id, principal.getName());

            if (bindingResult.hasErrors()) {
                updatedPost.setId(id);
                updatedPost.setUser(existingPost.getUser());
                return "editPost";
            }

            postService.updatePost(id, updatedPost, principal.getName());
            redirectAttributes.addFlashAttribute("successMessage", "Post updated successfully.");
            return "redirect:/";
        } catch (PostNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/";
        } catch (UnauthorizedPostAccessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "You are not authorized to update this post.");
            return "redirect:/";
        }
    }

    // 投稿削除
    @PostMapping("/posts/delete/{id}")
    public String deletePost(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirectAttributes
    ) {
        try {
            postService.deletePost(id, principal.getName());
            redirectAttributes.addFlashAttribute("successMessage", "Post deleted successfully.");
            return "redirect:/";
        } catch (PostNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/";
        } catch (UnauthorizedPostAccessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/";
        }
    }
}