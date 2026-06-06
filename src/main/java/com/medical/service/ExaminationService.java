package com.medical.service;

import com.medical.exception.ResourceNotFoundException;
import com.medical.model.Examination;
import com.medical.model.MedicalRecord;
import com.medical.repository.ExaminationRepository;
import com.medical.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExaminationService {

    private final ExaminationRepository examinationRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public ExaminationService(ExaminationRepository examinationRepository,
                              MedicalRecordRepository medicalRecordRepository) {
        this.examinationRepository = examinationRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<Examination> findAll() {
        return examinationRepository.findAll();
    }

    public Examination findById(Long id) {
        return examinationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("检查", "id", id));
    }

    public Examination create(Examination examination) {
        return examinationRepository.save(examination);
    }

    public List<Examination> findByMedicalRecordId(Long medicalRecordId) {
        return examinationRepository.findByMedicalRecordId(medicalRecordId);
    }

    public void delete(Long id) {
        examinationRepository.deleteById(id);
    }
}