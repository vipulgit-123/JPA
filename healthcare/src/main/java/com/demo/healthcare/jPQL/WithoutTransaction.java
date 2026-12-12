package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.MedicalRecord;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.MedicinesRespository;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WithoutTransaction  implements CommandLineRunner {

    private final MedicalRecordRespository medicalRecordRespository;
    private final PatientRespository patientRespository;

    public WithoutTransaction(MedicalRecordRespository medicalRecordRespository, PatientRespository patientRespository) {
        this.medicalRecordRespository = medicalRecordRespository;
        this.patientRespository = patientRespository;
    }

    @Override
    public void run(String... args) throws Exception {


        Patient patient = new Patient("John Doe","john@example.com",30, Gender.MALE);
        patientRespository.save(patient);

        if (true){
            throw new RuntimeException("Simulated failure exception saving Patients");
        }

        MedicalRecord record = new MedicalRecord();
        record.setPatient(patient);
        record.setDiagnosis("HyperTension");
        medicalRecordRespository.save(record);

        patient.setMedicalRecord(record);
        patientRespository.save(patient);
    }
}
