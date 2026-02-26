package com.learnivo.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "certificate_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "certificate_type", nullable = false)
    private CertificateType certificateType;

    @Column(name = "min_score")
    private double minScore;

    @Column(name = "min_attendance_rate")
    private double minAttendanceRate;

    @Column(name = "min_hours")
    private int minHours;

    @Column(nullable = false)
    private boolean active;
}
