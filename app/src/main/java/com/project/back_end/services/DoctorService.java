package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new ArrayList<>();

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
    public Optional<Doctor> updateDoctor(int id, Doctor updatedDoctor) {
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
}
