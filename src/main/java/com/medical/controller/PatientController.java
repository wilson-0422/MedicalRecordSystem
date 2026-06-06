package com.medical.controller;

import com.medical.dto.PatientDTO;
import com.medical.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String name, Model model) {
        model.addAttribute("patients", patientService.search(name));
        model.addAttribute("searchName", name);
        return "patients/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patientService.findById(id));
        return "patients/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("patientDTO", new PatientDTO());
        return "patients/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("patientDTO") PatientDTO dto,
                         BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "patients/create";
        }
        patientService.create(dto);
        redirectAttributes.addFlashAttribute("success", "患者信息添加成功");
        return "redirect:/patients";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patientService.findById(id));
        model.addAttribute("patientDTO", new PatientDTO());
        return "patients/create";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("patientDTO") PatientDTO dto,
                       BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "patients/create";
        }
        patientService.update(id, dto);
        redirectAttributes.addFlashAttribute("success", "患者信息更新成功");
        return "redirect:/patients/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        patientService.delete(id);
        redirectAttributes.addFlashAttribute("success", "患者信息删除成功");
        return "redirect:/patients";
    }
}