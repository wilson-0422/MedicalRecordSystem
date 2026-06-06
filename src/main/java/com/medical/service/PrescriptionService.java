package com.medical.service;

import com.medical.dto.PrescriptionDTO;
import com.medical.exception.ResourceNotFoundException;
import com.medical.model.MedicalRecord;
import com.medical.model.Prescription;
import com.medical.repository.MedicalRecordRepository;
import com.medical.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository,
                               MedicalRecordRepository medicalRecordRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<Prescription> findAll() {
        return prescriptionRepository.findAll();
    }

    public Prescription findById(Long id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("处方", "id", id));
    }

    public Prescription create(PrescriptionDTO dto) {
        MedicalRecord record = medicalRecordRepository.findById(dto.getMedicalRecordId())
                .orElseThrow(() -> new ResourceNotFoundException("病历", "id", dto.getMedicalRecordId()));

        Prescription prescription = new Prescription();
        prescription.setMedicalRecord(record);
        prescription.setDrugName(dto.getDrugName());
        prescription.setSpecification(dto.getSpecification());
        prescription.setDosage(dto.getDosage());
        prescription.setFrequency(dto.getFrequency());
        prescription.setUsageMethod(dto.getUsageMethod());
        prescription.setQuantity(dto.getQuantity());
        prescription.setUnit(dto.getUnit());
        prescription.setDays(dto.getDays());
        prescription.setRemark(dto.getRemark());
        return prescriptionRepository.save(prescription);
    }

    public List<Prescription> findByMedicalRecordId(Long medicalRecordId) {
        return prescriptionRepository.findByMedicalRecordId(medicalRecordId);
    }

    public void delete(Long id) {
        prescriptionRepository.deleteById(id);
    }
}