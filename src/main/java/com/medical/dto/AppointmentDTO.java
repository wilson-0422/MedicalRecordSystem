package com.medical.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentDTO {

    @NotNull(message = "请选择患者")
    private Long patientId;

    @NotNull(message = "请选择医生")
    private Long doctorId;

    @NotNull(message = "请选择预约日期")
    private LocalDate appointmentDate;

    @NotNull(message = "请选择预约时间")
    private LocalTime appointmentTime;

    private String description;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }
    public LocalTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalTime appointmentTime) { this.appointmentTime = appointmentTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}