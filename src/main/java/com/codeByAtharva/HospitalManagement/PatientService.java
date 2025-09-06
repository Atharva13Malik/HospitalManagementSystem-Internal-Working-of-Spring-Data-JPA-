package com.codeByAtharva.HospitalManagement;

import com.codeByAtharva.HospitalManagement.entity.Patient;
import com.codeByAtharva.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Getter

@Setter//@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient getPatientById(Long id){

        Patient  p1=patientRepository.findById(id).orElseThrow();

        Patient p2=patientRepository.findById(id).orElseThrow();

        System.out.println(p1==p2);

//        p1.setName("yoyo");
//        System.out.println(p1.getName());

        return p1;

    }



}
