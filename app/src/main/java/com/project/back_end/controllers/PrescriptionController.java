package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import com.project.back_end.services.TokenService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
public class PrescriptionController {

    private final TokenService tokenService;

    private final List<Prescription> prescriptions = new ArrayList<>();

    public PrescriptionController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    // Get all prescriptions
    @GetMapping
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        return ResponseEntity.ok(prescriptions);
    }

    // Create prescription with token validation
    @PostMapping("/{token}")
    public ResponseEntity<Map<String, String>> createPrescription(
            @PathVariable String token,
            @Valid @RequestBody Prescription prescription) {

        Map<String, String> response = new HashMap<>();

        // Validate token
        boolean isValid = tokenService.validateToken(token);

        if (!isValid) {
            response.put("status", "error");
            response.put("message", "Invalid or expired token");

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        // Save prescription
        prescriptions.add(prescription);

        response.put("status", "success");
        response.put("message", "Prescription created successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get prescription by ID
    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(
            @PathVariable Long id) {

        return prescriptions.stream()
                .filter(p -> p.getPrescriptionId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete prescription
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePrescription(
            @PathVariable Long id) {

        Map<String, String> response = new HashMap<>();

        boolean removed = prescriptions.removeIf(
                p -> p.getPrescriptionId().equals(id));

        if (removed) {
            response.put("status", "success");
            response.put("message", "Prescription deleted successfully");

            return ResponseEntity.ok(response);
        }

        response.put("status", "error");
        response.put("message", "Prescription not found");

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}
