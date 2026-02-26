package com.learnivo.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "certificates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "certificate_number", nullable = false, unique = true)
    private String certificateNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CertificateType type;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CertificateStatus status;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt;

    @Column
    private String url;

    @Column(name = "is_validated")
    private boolean isValidated;

    @Column(name = "pdf_url")
    private String pdfUrl;

    @Column(name = "verification_code", unique = true)
    private String verificationCode;

    @Column(name = "qr_code_url")
    private String qrCodeUrl;

    @PrePersist
    protected void onCreate() {
        if (uploadedAt == null) {
            uploadedAt = LocalDateTime.now();
        }
        if (status == null) {
            status = CertificateStatus.ISSUED;
        }
    }
}
