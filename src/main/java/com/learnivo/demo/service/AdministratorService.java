package com.learnivo.demo.service;

import com.learnivo.demo.dto.AdministratorRequest;
import com.learnivo.demo.entity.Administrator;
import com.learnivo.demo.repository.AdministratorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdministratorService {

    private final AdministratorRepository administratorRepository;

    public List<Administrator> findAll() {
        return administratorRepository.findAll();
    }

    public Administrator findById(Long id) {
        return administratorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrator not found with id: " + id));
    }

    public Administrator create(AdministratorRequest request) {
        Administrator admin = Administrator.builder()
                .fullName(request.fullName())
                .email(request.email())
                .build();
        return administratorRepository.save(admin);
    }

    public Administrator update(Long id, AdministratorRequest request) {
        Administrator admin = findById(id);
        admin.setFullName(request.fullName());
        admin.setEmail(request.email());
        return administratorRepository.save(admin);
    }

    public void delete(Long id) {
        if (!administratorRepository.existsById(id)) {
            throw new RuntimeException("Administrator not found with id: " + id);
        }
        administratorRepository.deleteById(id);
    }
}
