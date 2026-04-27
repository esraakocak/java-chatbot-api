package com.esra.javachatbot.model;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(
        @NotBlank(message = "question alani bos olamaz")
        String question
) {
}
