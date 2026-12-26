package com.project.back_end.controllers;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
public class PrescriptionController {

    private final List<Map<String, Object>> prescriptions = new ArrayList<>();

    // Get all prescriptions
    @GetMapping
    public List<Map<String, Object>> getAllPrescriptions() {
        return prescriptions;
    }

    // Get prescription by ID
    @GetMapping("/{id}")
    public Map<String, Object> getPrescriptionById(@PathVariable int id) {
        return prescriptions.stream()
                .filter(p -> (int) p.get("prescriptionId") == id)
                .findFirst()
                .orElse(null);
    }

    // Create prescription
    @PostMapping
    public Map<String, Object> createPrescription(
            @RequestBody Map<String, Object> prescription) {
        prescriptions.add(prescription);
        return prescription;
    }

    // Update prescription
    @PutMapping("/{id}")
    public Map<String, Object> updatePrescription(
            @PathVariable int id,
            @RequestBody Map<String, Object> updatedPrescription) {

        for (int i = 0; i < prescriptions.size(); i++) {
            if ((int) prescriptions.get(i).get("prescriptionId") == id) {
                prescriptions.set(i, updatedPrescription);
                return updatedPrescription;
            }
        }

        return null;
    }

    // Delete prescription
    @DeleteMapping("/{id}")
    public String deletePrescription(@PathVariable int id) {
        boolean removed = prescriptions.removeIf(
                p -> (int) p.get("prescriptionId") == id
        );

        return removed ? "Prescription deleted successfully"
                       : "Prescription not found";
    }
}
