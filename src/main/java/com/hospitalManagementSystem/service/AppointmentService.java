package com.hospitalManagementSystem.service;

import com.hospitalManagementSystem.entity.Appointments;
import com.hospitalManagementSystem.entity.Doctor;
import com.hospitalManagementSystem.entity.Patient;
import com.hospitalManagementSystem.repository.AppointmentRepository;
import com.hospitalManagementSystem.repository.DoctorRepository;
import com.hospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public Appointments createNewAppointment(Appointments appointments, Long patientId, Long doctorId) {

        Patient patient = patientRepository.findById(patientId).orElseThrow();

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointments.setPatient(patient);
        appointments.setDoctor(doctor);

        appointmentRepository.save(appointments);

        return appointments;

    }

}
