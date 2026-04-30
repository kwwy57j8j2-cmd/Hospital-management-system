package com.hospital.hospital_management.controller;

import com.hospital.hospital_management.entity.Doctor;
import com.hospital.hospital_management.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {

    @Autowired
    private DoctorService service;

    @GetMapping("/doctors")
    public String doctors(Model model) {
        model.addAttribute("doctors", service.getAllDoctors());
        return "doctors";
    }

    @GetMapping("/doctor/add")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }

    @PostMapping("/doctor/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        service.saveDoctor(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/doctor/edit/{id}")
    public String editDoctor(@PathVariable Long id, Model model) {
        model.addAttribute("doctor", service.getDoctorById(id));
        return "doctor-form";
    }

    @GetMapping("/doctor/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        service.deleteDoctor(id);
        return "redirect:/doctors";
    }
}