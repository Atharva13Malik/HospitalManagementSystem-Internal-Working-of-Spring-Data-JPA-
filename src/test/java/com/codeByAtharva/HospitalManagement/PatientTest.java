package com.codeByAtharva.HospitalManagement;

import com.codeByAtharva.HospitalManagement.entity.Patient;
import com.codeByAtharva.HospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)  // 🚀 Forces PostgreSQL
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList); // Should now print Vansha Malik & Yash Tyagi

        Patient p1=new Patient();
        patientRepository.save(p1);

    }

    @Test
    public void testTransactionMethods(){
      Patient patient=patientService.getPatientById(1l);

      System.out.println(patient);


    }

}
