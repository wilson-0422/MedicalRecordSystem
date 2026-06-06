package com.medical.repository;

import com.medical.model.Examination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExaminationRepository extends JpaRepository<Examination, Long> {
    List<Examination> findByMedicalRecordId(Long medicalRecordId);
}