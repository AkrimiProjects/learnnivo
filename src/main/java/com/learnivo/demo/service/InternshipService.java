package com.learnivo.demo.service;

import com.learnivo.demo.dto.InternshipRequest;
import com.learnivo.demo.entity.Internship;
import com.learnivo.demo.entity.InternshipApplication;
import com.learnivo.demo.entity.InternshipStatus;
import com.learnivo.demo.repository.InternshipApplicationRepository;
import com.learnivo.demo.repository.InternshipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipService {

    private final InternshipRepository internshipRepository;
    private final InternshipApplicationRepository applicationRepository;

    public List<Internship> findAll() {
        return internshipRepository.findAll();
    }

    public Internship findById(Long id) {
        return internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Internship not found with id: " + id));
    }

    public List<Internship> findByStatus(InternshipStatus status) {
        return internshipRepository.findByStatus(status);
    }

    public Internship create(InternshipRequest request) {
        InternshipApplication application = applicationRepository.findById(request.applicationId())
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + request.applicationId()));

        Internship internship = Internship.builder()
                .application(application)
                .startDate(request.startDate())
                .endDate(request.endDate())
                .objectives(request.objectives())
                .status(request.status() != null ? request.status() : InternshipStatus.IN_PROGRESS)
                .build();
        return internshipRepository.save(internship);
    }

    public Internship update(Long id, InternshipRequest request) {
        Internship internship = findById(id);
        internship.setStartDate(request.startDate());
        internship.setEndDate(request.endDate());
        internship.setObjectives(request.objectives());
        if (request.status() != null) internship.setStatus(request.status());
        return internshipRepository.save(internship);
    }

    public Internship updateStatus(Long id, InternshipStatus status) {
        Internship internship = findById(id);
        internship.setStatus(status);
        return internshipRepository.save(internship);
    }

    public void delete(Long id) {
        if (!internshipRepository.existsById(id)) {
            throw new RuntimeException("Internship not found with id: " + id);
        }
        internshipRepository.deleteById(id);
    }
}
