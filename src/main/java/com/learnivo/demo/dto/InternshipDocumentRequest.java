package com.learnivo.demo.dto;

import com.learnivo.demo.entity.InternshipDocumentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InternshipDocumentRequest(
        @NotNull(message = "Internship ID is required")
        Long internshipId,

        @NotNull(message = "Document type is required")
        InternshipDocumentType type,

        @NotBlank(message = "URL is required")
        String url,

        String comment,

        boolean isValidated
) {}
