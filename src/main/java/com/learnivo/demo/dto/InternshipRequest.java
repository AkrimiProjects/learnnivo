package com.learnivo.demo.dto;

import com.learnivo.demo.entity.InternshipStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record InternshipRequest(
        @NotNull(message = "Application ID is required")
        Long applicationId,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        String objectives,

        InternshipStatus status
) {}
