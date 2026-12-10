package com.example.board.controller;

import com.example.board.entity.Post;
import com.example.board.service.PostService;
import com.example.board.service.exception.PostNotFoundException;
import com.example.board.service.exception.UnauthorizedPostAccessException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;
import java.security.Principal;

@Controller
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @InitBinder("post")
    void bindPostFields(WebDataBinder binder) {
        binder.setAllowedFields("title", "content");
    }

    // 投稿一覧表示・検索・ページネーション
    @GetMapping("/")
    public String index(
            @RequestParam(name = "keyword", required = false, defaultValue = "") String keyword,
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            Model model
    ) {
        int pageSize = 5;

        if (page < 0) {
            page = 0;
        }

        String trimmedKeyword = keyword == null ? "" : keyword.trim();

        // JPA accepts an int offset; a large page number can exceed it after multiplication.
        int queryPage = Math.min(page, Integer.MAX_VALUE / pageSize);
        Pageable pageable = PageRequest.of(
                queryPage,
                pageSize,
                Sort.by(Sort.Direction.DESC, "id")
        );

        Page<Post> postPage;

        if (trimmedKeyword.isEmpty()) {
            postPage = postService.findAllPosts(pageable);
        } else {
            postPage = postService.searchPosts(trimmedKeyword, pageable);
        }

        int lastPage = Math.max(0, postPage.getTotalPages() - 1);
        if (page > lastPage) {
            String redirect = "redirect:/?page=" + lastPage;
            if (!trimmedKeyword.isEmpty()) {
                redirect += "&keyword=" + UriUtils.encode(trimmedKeyword, StandardCharsets.UTF_8);
            }
            return redirect;
        }

        model.addAttribute("postPage", postPage);
        model.addAttribute("posts", postPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", postPage.getTotalPages());
        model.addAttribute("totalItems", postPage.getTotalElements());
        model.addAttribute("keyword", trimmedKeyword);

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
    @GetMapping("/posts/{id}/edit")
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
    @PostMapping("/posts/{id}/delete")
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