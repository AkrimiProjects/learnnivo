package com.learnivo.demo.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record InternshipEvaluationRequest(
        @NotNull(message = "Internship ID is required")
        Long internshipId,

        @NotNull(message = "Score is required")
        @DecimalMin(value = "0.0", message = "Score must be >= 0")
        @DecimalMax(value = "20.0", message = "Score must be <= 20")
        Double score,

        String feedback
) {}
