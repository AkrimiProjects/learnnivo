package com.learnivo.demo.service;

import com.learnivo.demo.dto.InternshipOfferRequest;
import com.learnivo.demo.entity.InternshipOffer;
import com.learnivo.demo.entity.OfferStatus;
import com.learnivo.demo.entity.Tutor;
import com.learnivo.demo.repository.InternshipOfferRepository;
import com.learnivo.demo.repository.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipOfferService {

    private final InternshipOfferRepository offerRepository;
    private final TutorRepository tutorRepository;

    public List<InternshipOffer> findAll() {
        return offerRepository.findAll();
    }

    public InternshipOffer findById(Long id) {
        return offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Internship offer not found with id: " + id));
    }

    public List<InternshipOffer> findByStatus(OfferStatus status) {
        return offerRepository.findByStatus(status);
    }

    public List<InternshipOffer> findByTutor(Long tutorId) {
        return offerRepository.findByTutorId(tutorId);
    }

    public InternshipOffer create(InternshipOfferRequest request) {
        Tutor tutor = request.tutorId() != null
                ? tutorRepository.findById(request.tutorId())
                    .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + request.tutorId()))
                : null;

        InternshipOffer offer = InternshipOffer.builder()
                .title(request.title())
                .company(request.company())
                .location(request.location())
                .deadline(request.deadline())
                .status(request.status() != null ? request.status() : OfferStatus.OPEN)
                .tutor(tutor)
                .build();
        return offerRepository.save(offer);
    }

    public InternshipOffer update(Long id, InternshipOfferRequest request) {
        InternshipOffer offer = findById(id);
        offer.setTitle(request.title());
        offer.setCompany(request.company());
        offer.setLocation(request.location());
        offer.setDeadline(request.deadline());
        if (request.status() != null) offer.setStatus(request.status());
        if (request.tutorId() != null) {
            Tutor tutor = tutorRepository.findById(request.tutorId())
                    .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + request.tutorId()));
            offer.setTutor(tutor);
        }
        return offerRepository.save(offer);
    }

    public InternshipOffer updateStatus(Long id, OfferStatus status) {
        InternshipOffer offer = findById(id);
        offer.setStatus(status);
        return offerRepository.save(offer);
    }

    public void delete(Long id) {
        if (!offerRepository.existsById(id)) {
            throw new RuntimeException("Internship offer not found with id: " + id);
        }
        offerRepository.deleteById(id);
    }
}
