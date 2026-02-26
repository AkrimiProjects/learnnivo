package com.learnivo.demo.dto;

import com.learnivo.demo.entity.OfferStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record InternshipOfferRequest(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Company is required")
        String company,

        String location,

        LocalDate deadline,

        OfferStatus status,

        Long tutorId
) {}
