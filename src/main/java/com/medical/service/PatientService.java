package com.medical.service;

import com.medical.dto.PatientDTO;
import com.medical.exception.ResourceNotFoundException;
import com.medical.model.Patient;
import com.medical.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("患者", "id", id));
    }

    public Patient create(PatientDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setGender(dto.getGender());
        patient.setBirthDate(dto.getBirthDate());
        patient.setIdCard(dto.getIdCard());
        patient.setPhone(dto.getPhone());
        patient.setAddress(dto.getAddress());
        patient.setBloodType(dto.getBloodType());
        patient.setAllergyHistory(dto.getAllergyHistory());
        return patientRepository.save(patient);
    }

    public Patient update(Long id, PatientDTO dto) {
        Patient patient = findById(id);
        patient.setName(dto.getName());
        patient.setGender(dto.getGender());
        patient.setBirthDate(dto.getBirthDate());
        patient.setIdCard(dto.getIdCard());
        patient.setPhone(dto.getPhone());
        patient.setAddress(dto.getAddress());
        patient.setBloodType(dto.getBloodType());
        patient.setAllergyHistory(dto.getAllergyHistory());
        return patientRepository.save(patient);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }

    public List<Patient> search(String name) {
        if (name == null || name.isBlank()) {
            return findAll();
        }
        return patientRepository.findByNameContaining(name);
    }
}