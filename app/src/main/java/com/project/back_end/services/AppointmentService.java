package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    // Get appointment by ID
    public Optional<Appointment> getAppointmentById(int id) {
        return appointments.stream()
                .filter(a -> a.getAppointmentId() == id)
                .findFirst();
    }

    // Create appointment
    public Appointment createAppointment(Appointment appointment) {
        appointments.add(appointment);
        return appointment;
    }

    // Update appointment
    public Optional<Appointment> updateAppointment(
            int id, Appointment updatedAppointment) {

        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getAppointmentId() == id) {
                appointments.set(i, updatedAppointment);
                return Optional.of(updatedAppointment);
            }
        }

        return Optional.empty();
    }

    // Delete appointment
    public boolean deleteAppointment(int id) {
        return appointments.removeIf(
                a -> a.getAppointmentId() == id
        );
    }
}
