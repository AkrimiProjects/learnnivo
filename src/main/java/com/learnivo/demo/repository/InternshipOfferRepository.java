package com.learnivo.demo.repository;

import com.learnivo.demo.entity.InternshipOffer;
import com.learnivo.demo.entity.OfferStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipOfferRepository extends JpaRepository<InternshipOffer, Long> {
    List<InternshipOffer> findByStatus(OfferStatus status);
    List<InternshipOffer> findByTutorId(Long tutorId);
    List<InternshipOffer> findByCompanyContainingIgnoreCase(String company);
}
