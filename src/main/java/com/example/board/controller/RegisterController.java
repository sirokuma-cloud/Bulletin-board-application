package com.example.board.controller;

import com.example.board.service.UserService;
import com.example.board.service.exception.DuplicateUsernameException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.nio.charset.StandardCharsets;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new RegistrationForm("", ""));
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("user") RegistrationForm form,
            BindingResult errors
    ) {
        // BCrypt limits the encoded input to 72 bytes, including multibyte characters.
        if (form.password() != null && form.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            errors.rejectValue("password", "length", "Password must be 72 bytes or less");
        }
        if (errors.hasErrors()) {
            return "register";
        }

        try {
            userService.registerUser(form.username(), form.password());
            return "redirect:/login";
        } catch (DuplicateUsernameException e) {
            errors.rejectValue("username", "duplicate", e.getMessage());
            return "register";
        }
    }
}
