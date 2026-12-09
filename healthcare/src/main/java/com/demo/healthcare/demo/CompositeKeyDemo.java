package com.demo.healthcare.demo;

import com.demo.healthcare.model.*;
import com.demo.healthcare.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CompositeKeyDemo implements CommandLineRunner {

    private final DoctorRespository doctorRespository;
    private final PrescriptionRespository prescriptionRespository;
    private final PatientRespository patientRespository;
    private final MedicinesRespository medicinesRespository;

    public CompositeKeyDemo(DoctorRespository doctorRespository,
                            PrescriptionRespository prescriptionRespository,
                            PatientRespository patientRespository,
                            MedicinesRespository medicinesRespository) {
        this.doctorRespository = doctorRespository;
        this.prescriptionRespository = prescriptionRespository;
        this.patientRespository = patientRespository;
        this.medicinesRespository = medicinesRespository;
    }


    @Override
    public void run(String... args) throws Exception {

        Doctor drSmith = new Doctor("Dr Smith");
        Patient alice = new Patient("Alice",33);
        alice.setDoctor(drSmith);

        Patient mark = new Patient("Mark",45);
        mark.setDoctor(drSmith);

        MedicalRecord aliceRecord = new MedicalRecord("Allergic to Paracetamol");
        alice.setMedicalRecord(aliceRecord);

        MedicalRecord markRecord = new MedicalRecord("Allergic to Amoxicillin");
        mark.setMedicalRecord(markRecord);

        patientRespository.saveAll(List.of(alice,mark));

        Medicines medicines1 = new Medicines("Paracetamol");
        Medicines medicines2= new Medicines("Ibuprofen");
        Medicines medicines3= new Medicines("Amoxicillin");

        medicinesRespository.saveAll(List.of(medicines1,medicines2,medicines3));

        Prescription prescription1 = new Prescription(
                drSmith,
                alice,
                List.of(medicines2,medicines3)
        );
        prescription1.setNotes("Test 1");

        Prescription prescription2 = new Prescription(
                drSmith,
                mark,
                List.of(medicines1,medicines2)
        );
        prescription2.setNotes("Test 2");

        prescriptionRespository.saveAll(List.of(prescription1,prescription2));



    }
}
