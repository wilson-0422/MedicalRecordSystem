package com.medical.controller;

import com.medical.dto.PrescriptionDTO;
import com.medical.service.PrescriptionService;
import com.medical.service.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final MedicalRecordService medicalRecordService;

    public PrescriptionController(PrescriptionService prescriptionService,
                                  MedicalRecordService medicalRecordService) {
        this.prescriptionService = prescriptionService;
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("prescriptions", prescriptionService.findAll());
        return "prescriptions/list";
    }

    @GetMapping("/create")
    public String createForm(@RequestParam(required = false) Long recordId, Model model) {
        PrescriptionDTO dto = new PrescriptionDTO();
        if (recordId != null) {
            dto.setMedicalRecordId(recordId);
        }
        model.addAttribute("prescriptionDTO", dto);
        model.addAttribute("records", medicalRecordService.findAll());
        return "prescriptions/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("prescriptionDTO") PrescriptionDTO dto,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("records", medicalRecordService.findAll());
            return "prescriptions/create";
        }
        var prescription = prescriptionService.create(dto);
        redirectAttributes.addFlashAttribute("success", "处方创建成功");
        return "redirect:/records/" + prescription.getMedicalRecord().getId();
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, @RequestParam Long recordId,
                         RedirectAttributes redirectAttributes) {
        prescriptionService.delete(id);
        redirectAttributes.addFlashAttribute("success", "处方已删除");
        return "redirect:/records/" + recordId;
    }
}