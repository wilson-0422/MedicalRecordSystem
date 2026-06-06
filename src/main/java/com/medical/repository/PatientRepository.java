package com.medical.repository;

import com.medical.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByIdCard(String idCard);
    List<Patient> findByNameContaining(String name);
}