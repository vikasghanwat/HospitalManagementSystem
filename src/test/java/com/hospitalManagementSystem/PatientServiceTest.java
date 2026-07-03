package com.hospitalManagementSystem;

import com.hospitalManagementSystem.dto.BloodGroupStats;
import com.hospitalManagementSystem.dto.CPatientInfo;
import com.hospitalManagementSystem.dto.IPatientInfo;
import com.hospitalManagementSystem.entity.Patient;
import com.hospitalManagementSystem.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient() {
        List<Patient> patientList = patientRepository.findAll();
        List<IPatientInfo> patientList1 = patientRepository.getAllPatientsInfo();
        List<CPatientInfo> patientList2 = patientRepository.getAllPatientsInfoConcrete();
        List<BloodGroupStats> patientList3 = patientRepository.getBloodGroupStats();

        for (var p : patientList) {
            System.out.println(p);
        }

        int rowsAffected = patientRepository.updatePatientNameWithId("Vikas Ghanwat", 1L);
        System.out.println(rowsAffected);
    }
}
