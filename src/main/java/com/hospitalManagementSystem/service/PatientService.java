package com.hospitalManagementSystem.service;

import com.hospitalManagementSystem.entity.Patient;
import com.hospitalManagementSystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    /*without @Transactional hibernate always check value in db if use @Transactional it will 1st check in Persistence context
    and if we compare two obj l.e byId == byId2 it will return true*/
    @Transactional
    public void getData() {
        Patient byId = patientRepository.findById(1L).orElseThrow();
        Patient byId1 = patientRepository.findById(1L).orElseThrow();

        System.out.println(byId + " " + byId1);
        System.out.println(byId == byId1);

        /*if we did any changes in obj then hibernate itself update the data once after @transaction commit
        of persistence context, and it is in sync with db*/
        byId.setName("Virat");
        System.out.println(byId);
    }

}
