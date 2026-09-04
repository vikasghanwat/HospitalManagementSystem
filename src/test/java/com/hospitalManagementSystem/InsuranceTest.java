package com.hospitalManagementSystem;

import com.hospitalManagementSystem.entity.Appointments;
import com.hospitalManagementSystem.entity.Insurance;
import com.hospitalManagementSystem.entity.Patient;
import com.hospitalManagementSystem.service.AppointmentService;
import com.hospitalManagementSystem.service.InsuranceService;
import com.hospitalManagementSystem.service.PatientService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testAssignInsuranceToPatient() {
        Insurance insurance = Insurance.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_23G")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);

        System.out.println(updatedInsurance);

        // patientService.deletePatient(1L);
    }

    @Test
    public void testCreateNewAppointment() {

        Appointments appointment = Appointments.builder()
                .appointmentTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Cancer")
                .build();

        var updatedAppointment = appointmentService.createNewAppointment(appointment, 1L, 2L);
        System.out.println(updatedAppointment);

    }

}