package com.demo.healthcare.demo;

import com.demo.healthcare.model.Medicines;
import com.demo.healthcare.model.Prescription;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.MedicinesRespository;
import com.demo.healthcare.repository.PatientRespository;
import com.demo.healthcare.repository.PrescriptionRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class ManyToMany implements CommandLineRunner {

    private final MedicinesRespository medicinesRespository;
    private final PrescriptionRespository prescriptionRespository;

    public ManyToMany(MedicinesRespository medicinesRespository, PrescriptionRespository prescriptionRespository) {
        this.medicinesRespository = medicinesRespository;
        this.prescriptionRespository = prescriptionRespository;
    }

    @Override
    public void run(String... args) throws Exception {
        Medicines medicines1 = new Medicines("Paracetamol");
        Medicines medicines2= new Medicines("Ibuprofen");
        Medicines medicines3 = new Medicines("Sumo");
        Medicines medicines4 = new Medicines("Amoxicillin");

        medicinesRespository.saveAll(List.of(medicines1,medicines2,medicines3,medicines4));

        Prescription prescription1 = new Prescription();
        prescription1.setMedicines(List.of(medicines1,medicines3));

        Prescription prescription2 = new Prescription();
        prescription2.setMedicines(List.of(medicines1,medicines2));

        Prescription prescription3 = new Prescription();
        prescription3.setMedicines(List.of(medicines1,medicines2,medicines4));

        prescriptionRespository.saveAll(List.of(prescription1,prescription2,prescription3));


    }
}
