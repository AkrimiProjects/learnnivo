package com.learnivo.demo.service;

import com.learnivo.demo.dto.StudentRequest;
import com.learnivo.demo.entity.Administrator;
import com.learnivo.demo.entity.Student;
import com.learnivo.demo.repository.AdministratorRepository;
import com.learnivo.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final AdministratorRepository administratorRepository;

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public List<Student> findByAdministrator(Long adminId) {
        return studentRepository.findByAdministratorId(adminId);
    }

    public Student create(StudentRequest request) {
        Administrator admin = request.administratorId() != null
                ? administratorRepository.findById(request.administratorId())
                    .orElseThrow(() -> new RuntimeException("Administrator not found with id: " + request.administratorId()))
                : null;

        Student student = Student.builder()
                .fullName(request.fullName())
                .email(request.email())
                .administrator(admin)
                .build();
        return studentRepository.save(student);
    }

    public Student update(Long id, StudentRequest request) {
        Student student = findById(id);
        student.setFullName(request.fullName());
        student.setEmail(request.email());
        if (request.administratorId() != null) {
            Administrator admin = administratorRepository.findById(request.administratorId())
                    .orElseThrow(() -> new RuntimeException("Administrator not found with id: " + request.administratorId()));
            student.setAdministrator(admin);
        }
        return studentRepository.save(student);
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
