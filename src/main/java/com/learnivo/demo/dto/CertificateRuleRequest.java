package com.learnivo.demo.dto;

import com.learnivo.demo.entity.CertificateType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CertificateRuleRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotNull(message = "Certificate type is required")
        CertificateType certificateType,

        @PositiveOrZero
        double minScore,

        @PositiveOrZero
        double minAttendanceRate,

        @PositiveOrZero
        int minHours,

        boolean active
) {
}
