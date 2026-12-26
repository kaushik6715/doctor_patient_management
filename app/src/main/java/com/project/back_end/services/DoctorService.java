package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.models.Login;

import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.time.LocalDate;
import java.util.*;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new ArrayList<>();

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public DoctorService(
            AuthenticationManager authenticationManager,
            TokenService tokenService) {

        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return doctors;
    }

    // Get doctor by ID
    public Optional<Doctor> getDoctorById(int id) {
        return doctors.stream()
                .filter(doctor -> doctor.getDoctorId() == id)
                .findFirst();
    }

    // Add new doctor
    public Doctor addDoctor(Doctor doctor) {
        doctors.add(doctor);
        return doctor;
    }

    // Update doctor
    public Optional<Doctor> updateDoctor(
            int id, Doctor updatedDoctor) {

        for (int i = 0; i < doctors.size(); i++) {

            if (doctors.get(i).getDoctorId() == id) {

                doctors.set(i, updatedDoctor);
                return Optional.of(updatedDoctor);
            }
        }

        return Optional.empty();
    }

    // Delete doctor
    public boolean deleteDoctor(int id) {
        return doctors.removeIf(
                doctor -> doctor.getDoctorId() == id
        );
    }

    // Get available time slots for a specific doctor and date
    public List<String> getAvailableTimes(
            int doctorId, LocalDate date) {

        Optional<Doctor> doctor = getDoctorById(doctorId);

        if (doctor.isPresent()) {
            return doctor.get().getAvailableTimes();
        }

        return Collections.emptyList();
    }

    // Validate doctor login credentials
    public ResponseEntity<Map<String, String>> validateDoctorLogin(
            Login login) {

        Map<String, String> response = new HashMap<>();

        try {

            if (login == null
                    || login.getEmail() == null
                    || login.getPassword() == null) {

                response.put("status", "error");
                response.put("message", "Email and password are required");

                return ResponseEntity
                        .badRequest()
                        .body(response);
            }

            // Authenticate user credentials
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            login.getEmail(),
                            login.getPassword()
                    )
            );

            // Generate JWT token
            String token = tokenService.generateToken(
                    login.getEmail()
            );

            response.put("status", "success");
            response.put("message", "Doctor login successful");
            response.put("token", token);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            response.put("status", "error");
            response.put("message", "Invalid email or password");

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }
    }
}
