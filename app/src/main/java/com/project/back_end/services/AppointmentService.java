package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import com.project.back_end.repositories.AppointmentRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Get appointment by ID
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    // Book a new appointment using repository
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    // Book appointment
    public Appointment bookAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    // Get appointments for a doctor on a specific date
    public List<Appointment> getAppointmentsByDoctorAndDate(
            Long doctorId, LocalDate date) {

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();

        return appointmentRepository
                .findByDoctor_IdAndAppointmentTimeBetween(
                        doctorId,
                        startOfDay,
                        endOfDay
                );
    }

    // Update appointment
    public Optional<Appointment> updateAppointment(
            Long id, Appointment updatedAppointment) {

        return appointmentRepository.findById(id)
                .map(existingAppointment -> {

                    existingAppointment.setDoctor(
                            updatedAppointment.getDoctor());

                    existingAppointment.setPatient(
                            updatedAppointment.getPatient());

                    existingAppointment.setAppointmentTime(
                            updatedAppointment.getAppointmentTime());

                    existingAppointment.setStatus(
                            updatedAppointment.getStatus());

                    existingAppointment.setReason(
                            updatedAppointment.getReason());

                    return appointmentRepository.save(existingAppointment);
                });
    }

    // Delete appointment
    public boolean deleteAppointment(Long id) {

        if (!appointmentRepository.existsById(id)) {
            return false;
        }

        appointmentRepository.deleteById(id);
        return true;
    }
}
