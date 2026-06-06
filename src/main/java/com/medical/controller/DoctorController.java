package com.medical.controller;

import com.medical.service.DoctorService;
import com.medical.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    private final DepartmentService departmentService;

    public DoctorController(DoctorService doctorService, DepartmentService departmentService) {
        this.doctorService = doctorService;
        this.departmentService = departmentService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) Long departmentId, Model model) {
        if (departmentId != null) {
            model.addAttribute("doctors", doctorService.findByDepartmentId(departmentId));
        } else {
            model.addAttribute("doctors", doctorService.findAll());
        }
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("selectedDepartmentId", departmentId);
        return "doctors/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("doctor", doctorService.findById(id));
        return "doctors/schedule";
    }
}