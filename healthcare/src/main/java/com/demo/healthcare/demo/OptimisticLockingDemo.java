package com.demo.healthcare.demo;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class OptimisticLockingDemo implements CommandLineRunner {

    private final PatientRespository patientRespository;

    public OptimisticLockingDemo(PatientRespository patientRespository) {
        this.patientRespository = patientRespository;
    }



    @Override
    public void run(String... args) throws Exception {

        Doctor drSmith = new Doctor("Dr Smith");
        Patient alice = new Patient("Alice",33);
        alice.setGender(Gender.MALE);
        alice.setDoctor(drSmith);
        patientRespository.save(alice);

        Patient patient1 = patientRespository.findById(1L).get();
        patient1.setName("New Patient 1");
        patientRespository.save(patient1);

    }
}
