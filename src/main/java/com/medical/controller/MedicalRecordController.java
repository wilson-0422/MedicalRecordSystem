package com.medical.controller;

import com.medical.dto.MedicalRecordDTO;
import com.medical.service.MedicalRecordService;
import com.medical.service.PatientService;
import com.medical.service.DoctorService;
import com.medical.service.PrescriptionService;
import com.medical.service.ExaminationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;
    private final PatientService patientService;
    private final DoctorService doctorService;
    private final PrescriptionService prescriptionService;
    private final ExaminationService examinationService;

    public MedicalRecordController(MedicalRecordService medicalRecordService,
                                   PatientService patientService, DoctorService doctorService,
                                   PrescriptionService prescriptionService, ExaminationService examinationService) {
        this.medicalRecordService = medicalRecordService;
        this.patientService = patientService;
        this.doctorService = doctorService;
        this.prescriptionService = prescriptionService;
        this.examinationService = examinationService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("records", medicalRecordService.findAll());
        return "records/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("record", medicalRecordService.findById(id));
        model.addAttribute("prescriptions", prescriptionService.findByMedicalRecordId(id));
        model.addAttribute("examinations", examinationService.findByMedicalRecordId(id));
        return "records/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("medicalRecordDTO", new MedicalRecordDTO());
        model.addAttribute("patients", patientService.findAll());
        model.addAttribute("doctors", doctorService.findAll());
        return "records/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("medicalRecordDTO") MedicalRecordDTO dto,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("patients", patientService.findAll());
            model.addAttribute("doctors", doctorService.findAll());
            return "records/create";
        }
        var record = medicalRecordService.create(dto);
        redirectAttributes.addFlashAttribute("success", "病历创建成功");
        return "redirect:/records/" + record.getId();
    }

    @GetMapping("/patient/{patientId}")
    public String byPatient(@PathVariable Long patientId, Model model) {
        model.addAttribute("records", medicalRecordService.findByPatientId(patientId));
        model.addAttribute("patient", patientService.findById(patientId));
        return "records/list";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        medicalRecordService.delete(id);
        redirectAttributes.addFlashAttribute("success", "病历已删除");
        return "redirect:/records";
    }
}