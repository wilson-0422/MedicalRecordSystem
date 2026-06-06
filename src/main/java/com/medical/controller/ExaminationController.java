package com.medical.controller;

import com.medical.model.Examination;
import com.medical.service.ExaminationService;
import com.medical.service.MedicalRecordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/examinations")
public class ExaminationController {

    private final ExaminationService examinationService;
    private final MedicalRecordService medicalRecordService;

    public ExaminationController(ExaminationService examinationService,
                                 MedicalRecordService medicalRecordService) {
        this.examinationService = examinationService;
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("examinations", examinationService.findAll());
        return "examinations/list";
    }

    @GetMapping("/create")
    public String createForm(@RequestParam(required = false) Long recordId, Model model) {
        model.addAttribute("examination", new Examination());
        model.addAttribute("records", medicalRecordService.findAll());
        model.addAttribute("selectedRecordId", recordId);
        return "examinations/create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Examination examination, @RequestParam Long recordId,
                         RedirectAttributes redirectAttributes) {
        var record = medicalRecordService.findById(recordId);
        examination.setMedicalRecord(record);
        examinationService.create(examination);
        redirectAttributes.addFlashAttribute("success", "检查项目创建成功");
        return "redirect:/records/" + recordId;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, @RequestParam Long recordId,
                         RedirectAttributes redirectAttributes) {
        examinationService.delete(id);
        redirectAttributes.addFlashAttribute("success", "检查项目已删除");
        return "redirect:/records/" + recordId;
    }
}