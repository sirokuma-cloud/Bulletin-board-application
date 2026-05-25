package com.example.board.entity;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;

class PostValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void titleShouldNotBeBlank() {
        Post post = new Post();
        post.setTitle("");
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertFalse(violations.isEmpty());
    }

    @Test
    void titleShouldBeWithin50Characters() {
        Post post = new Post();
        post.setTitle("a".repeat(51));
        post.setContent("This is valid content.");

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertFalse(violations.isEmpty());
    }

    @Test
    void contentShouldBeWithin500Characters() {
        Post post = new Post();
        post.setTitle("Valid title");
        post.setContent("a".repeat(501));

        Set<ConstraintViolation<Post>> violations = validator.validate(post);

        assertFalse(violations.isEmpty());
    }
}