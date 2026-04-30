package com.hospital.hospital_management.controller;

import com.hospital.hospital_management.entity.Patient;
import com.hospital.hospital_management.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/patients")
    public String patients(Model model) {
        model.addAttribute("patients", service.getAllPatients());
        return "patients";
    }

    @GetMapping("/patient/add")
    public String addPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    @PostMapping("/patient/save")
    public String savePatient(@ModelAttribute Patient patient) {
        service.savePatient(patient);
        return "redirect:/patients";
    }

    @GetMapping("/patient/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {
        model.addAttribute("patient", service.getPatientById(id));
        return "patient-form";
    }

    @GetMapping("/patient/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        service.deletePatient(id);
        return "redirect:/patients";
    }
}