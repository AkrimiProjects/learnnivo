package com.learnivo.demo.dto;

import com.learnivo.demo.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record InternshipApplicationRequest(
        @NotNull(message = "Student ID is required")
        Long studentId,

        @NotNull(message = "Offer ID is required")
        Long offerId,

        ApplicationStatus status,

        String cvUrl,

        String motivation
) {}
