package com.project.back_end.controllers;

import com.project.back_end.models.Doctor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final List<Doctor> doctors = new ArrayList<>();

    // Get all doctors
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctors;
    }

    // Get doctor by ID
    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable int id) {
        return doctors.stream()
                .filter(doctor -> doctor.getDoctorId() == id)
                .findFirst()
                .orElse(null);
    }

    // Add a new doctor
    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        doctors.add(doctor);
        return doctor;
    }

    // Update doctor details
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable int id,
                               @RequestBody Doctor updatedDoctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getDoctorId() == id) {
                doctors.set(i, updatedDoctor);
                return updatedDoctor;
            }
        }
        return null;
    }

    // Delete doctor
    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable int id) {
        boolean removed = doctors.removeIf(
                doctor -> doctor.getDoctorId() == id
        );

        return removed ? "Doctor deleted successfully"
                       : "Doctor not found";
    }
}
