package com.learnivo.demo.dto;

import com.learnivo.demo.entity.CertificateStatus;
import com.learnivo.demo.entity.CertificateType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CertificateRequest(
        @NotBlank(message = "Certificate number is required")
        String certificateNumber,

        @NotNull(message = "Type is required")
        CertificateType type,

        CertificateStatus status,

        String url,

        boolean isValidated,

        String pdfUrl,

        String verificationCode,

        String qrCodeUrl
) {
}
