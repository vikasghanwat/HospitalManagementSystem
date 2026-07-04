package com.hospitalManagementSystem;

import com.hospitalManagementSystem.repository.PatientRepository;
import com.hospitalManagementSystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatient() {
/*        List<Patient> patientList = patientRepository.findAll();
        List<IPatientInfo> patientList1 = patientRepository.getAllPatientsInfo();
        List<CPatientInfo> patientList2 = patientRepository.getAllPatientsInfoConcrete();
        List<BloodGroupStats> patientList3 = patientRepository.getBloodGroupStats();

        for (var p : patientList) {
            System.out.println(p);
        }

        int rowsAffected = patientRepository.updatePatientNameWithId("Vikas Ghanwat", 1L);
        System.out.println(rowsAffected);*/
    }

    /*this test case is used to to check persistence context behaviour*/
    @Test
    public void testPersistenceContext() {
        patientService.getData();
    }
}
