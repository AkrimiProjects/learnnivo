package com.learnivo.demo.service;

import com.learnivo.demo.dto.InternshipDocumentRequest;
import com.learnivo.demo.entity.Internship;
import com.learnivo.demo.entity.InternshipDocument;
import com.learnivo.demo.entity.InternshipDocumentType;
import com.learnivo.demo.repository.InternshipDocumentRepository;
import com.learnivo.demo.repository.InternshipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipDocumentService {

    private final InternshipDocumentRepository documentRepository;
    private final InternshipRepository internshipRepository;

    public List<InternshipDocument> findAll() {
        return documentRepository.findAll();
    }

    public InternshipDocument findById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + id));
    }

    public List<InternshipDocument> findByInternship(Long internshipId) {
        return documentRepository.findByInternshipId(internshipId);
    }

    public List<InternshipDocument> findByInternshipAndType(Long internshipId, InternshipDocumentType type) {
        return documentRepository.findByInternshipIdAndType(internshipId, type);
    }

    public InternshipDocument create(InternshipDocumentRequest request) {
        Internship internship = internshipRepository.findById(request.internshipId())
                .orElseThrow(() -> new RuntimeException("Internship not found with id: " + request.internshipId()));

        InternshipDocument document = InternshipDocument.builder()
                .internship(internship)
                .type(request.type())
                .url(request.url())
                .comment(request.comment())
                .isValidated(request.isValidated())
                .build();
        return documentRepository.save(document);
    }

    public InternshipDocument update(Long id, InternshipDocumentRequest request) {
        InternshipDocument document = findById(id);
        document.setType(request.type());
        document.setUrl(request.url());
        document.setComment(request.comment());
        document.setValidated(request.isValidated());
        return documentRepository.save(document);
    }

    public InternshipDocument validate(Long id) {
        InternshipDocument document = findById(id);
        document.setValidated(true);
        return documentRepository.save(document);
    }

    public void delete(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new RuntimeException("Document not found with id: " + id);
        }
        documentRepository.deleteById(id);
    }
}
