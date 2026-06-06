package com.medical.service;

import com.medical.dto.MedicalRecordDTO;
import com.medical.exception.ResourceNotFoundException;
import com.medical.model.Doctor;
import com.medical.model.MedicalRecord;
import com.medical.model.Patient;
import com.medical.repository.DoctorRepository;
import com.medical.repository.MedicalRecordRepository;
import com.medical.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository,
                                PatientRepository patientRepository,
                                DoctorRepository doctorRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    public List<MedicalRecord> findAll() {
        return medicalRecordRepository.findAll();
    }

    public MedicalRecord findById(Long id) {
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("病历", "id", id));
    }

    public MedicalRecord create(MedicalRecordDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("患者", "id", dto.getPatientId()));
        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("医生", "id", dto.getDoctorId()));

        MedicalRecord record = new MedicalRecord();
        record.setPatient(patient);
        record.setDoctor(doctor);
        record.setChiefComplaint(dto.getChiefComplaint());
        record.setDiagnosis(dto.getDiagnosis());
        record.setPresentIllness(dto.getPresentIllness());
        record.setPastHistory(dto.getPastHistory());
        record.setPhysicalExamination(dto.getPhysicalExamination());
        record.setAuxiliaryExamination(dto.getAuxiliaryExamination());
        record.setTreatmentOpinion(dto.getTreatmentOpinion());
        record.setDoctorAdvice(dto.getDoctorAdvice());
        record.setRecordType(dto.getRecordType() != null ? dto.getRecordType() : "初诊");
        if (dto.getVisitDate() != null) {
            record.setVisitDate(dto.getVisitDate());
        }
        return medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> findByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatientIdOrderByVisitDateDesc(patientId);
    }

    public void delete(Long id) {
        medicalRecordRepository.deleteById(id);
    }
}