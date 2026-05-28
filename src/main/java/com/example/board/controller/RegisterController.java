package com.example.board.controller;

import com.example.board.entity.User;
import com.example.board.service.UserService;
import com.example.board.service.exception.DuplicateUsernameException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    // 登録画面表示
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // ユーザー保存
    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute User user,
            Model model
    ) {
        try {
            userService.registerUser(user);
            return "redirect:/login";
        } catch (DuplicateUsernameException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}