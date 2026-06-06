package com.medical.controller;

import com.medical.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final DepartmentService departmentService;
    private final AppointmentService appointmentService;
    private final MedicalRecordService medicalRecordService;

    public DashboardController(PatientService patientService, DoctorService doctorService,
                               DepartmentService departmentService, AppointmentService appointmentService,
                               MedicalRecordService medicalRecordService) {
        this.patientService = patientService;
        this.doctorService = doctorService;
        this.departmentService = departmentService;
        this.appointmentService = appointmentService;
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("patientCount", patientService.findAll().size());
        model.addAttribute("doctorCount", doctorService.findAll().size());
        model.addAttribute("departmentCount", departmentService.findAll().size());
        model.addAttribute("appointmentCount", appointmentService.findAll().size());
        model.addAttribute("recordCount", medicalRecordService.findAll().size());
        model.addAttribute("recentAppointments", appointmentService.findAll().stream().limit(5).toList());
        return "index";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("patientCount", patientService.findAll().size());
        model.addAttribute("doctorCount", doctorService.findAll().size());
        model.addAttribute("departmentCount", departmentService.findAll().size());
        model.addAttribute("appointmentCount", appointmentService.findAll().size());
        model.addAttribute("recordCount", medicalRecordService.findAll().size());
        model.addAttribute("appointments", appointmentService.findAll());
        return "admin/dashboard";
    }
}