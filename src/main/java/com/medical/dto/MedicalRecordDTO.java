package com.medical.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class MedicalRecordDTO {

    @NotNull(message = "请选择患者")
    private Long patientId;

    @NotNull(message = "请选择医生")
    private Long doctorId;

    @NotBlank(message = "主诉不能为空")
    private String chiefComplaint;

    private String diagnosis;
    private String presentIllness;
    private String pastHistory;
    private String physicalExamination;
    private String auxiliaryExamination;
    private String treatmentOpinion;
    private String doctorAdvice;
    private String recordType;
    private LocalDateTime visitDate;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public String getChiefComplaint() { return chiefComplaint; }
    public void setChiefComplaint(String chiefComplaint) { this.chiefComplaint = chiefComplaint; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getPresentIllness() { return presentIllness; }
    public void setPresentIllness(String presentIllness) { this.presentIllness = presentIllness; }
    public String getPastHistory() { return pastHistory; }
    public void setPastHistory(String pastHistory) { this.pastHistory = pastHistory; }
    public String getPhysicalExamination() { return physicalExamination; }
    public void setPhysicalExamination(String physicalExamination) { this.physicalExamination = physicalExamination; }
    public String getAuxiliaryExamination() { return auxiliaryExamination; }
    public void setAuxiliaryExamination(String auxiliaryExamination) { this.auxiliaryExamination = auxiliaryExamination; }
    public String getTreatmentOpinion() { return treatmentOpinion; }
    public void setTreatmentOpinion(String treatmentOpinion) { this.treatmentOpinion = treatmentOpinion; }
    public String getDoctorAdvice() { return doctorAdvice; }
    public void setDoctorAdvice(String doctorAdvice) { this.doctorAdvice = doctorAdvice; }
    public String getRecordType() { return recordType; }
    public void setRecordType(String recordType) { this.recordType = recordType; }
    public LocalDateTime getVisitDate() { return visitDate; }
    public void setVisitDate(LocalDateTime visitDate) { this.visitDate = visitDate; }
}