package com.example.board.entity;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PostValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void validPostShouldPassValidation() {
        Post post = new Post();
        post.setTitle("Valid title");
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertTrue(violations.isEmpty());
    }

    @Test
    void titleShouldNotBeBlank() {
        Post post = new Post();
        post.setTitle("");
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertEquals(1, violations.size());
        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Title is required"))
        );
    }

    @Test
    void contentShouldNotBeBlank() {
        Post post = new Post();
        post.setTitle("Valid title");
        post.setContent("");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertEquals(1, violations.size());
        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Content is required"))
        );
    }

    @Test
    void titleShouldBeWithin50Characters() {
        Post post = new Post();
        post.setTitle("a".repeat(51));
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertEquals(1, violations.size());
        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Title must be 50 characters or less"))
        );
    }

    @Test
    void contentShouldBeWithin500Characters() {
        Post post = new Post();
        post.setTitle("Valid title");
        post.setContent("a".repeat(501));

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertEquals(1, violations.size());
        assertTrue(
                violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Content must be 500 characters or less"))
        );
    }

    @Test
    void titleWithExactly50CharactersShouldPassValidation() {
        Post post = new Post();
        post.setTitle("a".repeat(50));
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertTrue(violations.isEmpty());
    }

    @Test
    void contentWithExactly500CharactersShouldPassValidation() {
        Post post = new Post();
        post.setTitle("Valid title");
        post.setContent("a".repeat(500));

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertTrue(violations.isEmpty());
    }
}
