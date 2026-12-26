```java
package com.project.back_end.controllers;

import com.project.back_end.models.Doctor;
import com.project.back_end.services.TokenService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final TokenService tokenService;

    private final List<Doctor> doctors = new ArrayList<>();

    public DoctorController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    // Get all doctors
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctors);
    }

    // Get doctor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(
            @PathVariable Long id) {

        return doctors.stream()
                .filter(doctor -> doctor.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Add doctor
    @PostMapping
    public ResponseEntity<Doctor> addDoctor(
            @RequestBody Doctor doctor) {

        doctors.add(doctor);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(doctor);
    }

    // Update doctor
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor updatedDoctor) {

        for (Doctor doctor : doctors) {

            if (doctor.getId().equals(id)) {

                doctor.setSpecialization(
                        updatedDoctor.getSpecialization());

                doctor.setPhone(
                        updatedDoctor.getPhone());

                doctor.setExperience(
                        updatedDoctor.getExperience());

                doctor.setAvailableTimes(
                        updatedDoctor.getAvailableTimes());

                return ResponseEntity.ok(doctor);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Delete doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(
            @PathVariable Long id) {

        boolean removed = doctors.removeIf(
                doctor -> doctor.getId().equals(id));

        if (removed) {
            return ResponseEntity.ok("Doctor deleted successfully");
        }

        return ResponseEntity.notFound().build();
    }

    // Get doctor availability with role and token validation
    @GetMapping("/availability/{role}/{doctorId}/{date}/{token}")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @PathVariable String role,
            @PathVariable Long doctorId,
            @PathVariable String date,
            @PathVariable String token) {

        Map<String, Object> response = new HashMap<>();

        // Validate token
        boolean isValid = tokenService.validateToken(token);

        if (!isValid) {

            response.put("success", false);
            response.put("message", "Invalid or expired token");
            response.put("role", role);

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        // Validate role
        if (!role.equalsIgnoreCase("DOCTOR")
                && !role.equalsIgnoreCase("ADMIN")) {

            response.put("success", false);
            response.put("message", "Unauthorized user role");

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(response);
        }

        // Validate date
        LocalDate appointmentDate;

        try {
            appointmentDate = LocalDate.parse(date);
        } catch (Exception e) {

            response.put("success", false);
            response.put("message", "Invalid date format. Use yyyy-MM-dd");

            return ResponseEntity.badRequest().body(response);
        }

        // Find doctor
        Optional<Doctor> doctorOptional = doctors.stream()
                .filter(d -> d.getId().equals(doctorId))
                .findFirst();

        if (!doctorOptional.isPresent()) {

            response.put("success", false);
            response.put("message", "Doctor not found");

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        Doctor doctor = doctorOptional.get();

        // Successful response
        response.put("success", true);
        response.put("message", "Doctor availability retrieved successfully");
        response.put("role", role);
        response.put("doctorId", doctorId);
        response.put("date", appointmentDate);
        response.put("availableTimes", doctor.getAvailableTimes());

        return ResponseEntity.ok(response);
    }
}
```
