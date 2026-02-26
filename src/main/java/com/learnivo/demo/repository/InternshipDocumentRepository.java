package com.learnivo.demo.repository;

import com.learnivo.demo.entity.InternshipDocument;
import com.learnivo.demo.entity.InternshipDocumentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipDocumentRepository extends JpaRepository<InternshipDocument, Long> {
    List<InternshipDocument> findByInternshipId(Long internshipId);
    List<InternshipDocument> findByInternshipIdAndType(Long internshipId, InternshipDocumentType type);
    List<InternshipDocument> findByIsValidated(boolean isValidated);
}
