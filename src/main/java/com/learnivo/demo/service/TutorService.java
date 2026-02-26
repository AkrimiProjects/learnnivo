package com.learnivo.demo.service;

import com.learnivo.demo.dto.TutorRequest;
import com.learnivo.demo.entity.Tutor;
import com.learnivo.demo.repository.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorService {

    private final TutorRepository tutorRepository;

    public List<Tutor> findAll() {
        return tutorRepository.findAll();
    }

    public Tutor findById(Long id) {
        return tutorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));
    }

    public Tutor create(TutorRequest request) {
        Tutor tutor = Tutor.builder()
                .fullName(request.fullName())
                .email(request.email())
                .specialty(request.specialty())
                .build();
        return tutorRepository.save(tutor);
    }

    public Tutor update(Long id, TutorRequest request) {
        Tutor tutor = findById(id);
        tutor.setFullName(request.fullName());
        tutor.setEmail(request.email());
        tutor.setSpecialty(request.specialty());
        return tutorRepository.save(tutor);
    }

    public void delete(Long id) {
        if (!tutorRepository.existsById(id)) {
            throw new RuntimeException("Tutor not found with id: " + id);
        }
        tutorRepository.deleteById(id);
    }
}
