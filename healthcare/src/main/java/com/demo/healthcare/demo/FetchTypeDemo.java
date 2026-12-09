package com.demo.healthcare.demo;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.MedicalRecord;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class FetchTypeDemo implements CommandLineRunner {

    private PatientRespository patientRespository;
    private DoctorRespository doctorRespository;

    public FetchTypeDemo(
                         PatientRespository patientRespository,
                         DoctorRespository doctorRespository) {
        this.patientRespository = patientRespository;
        this.doctorRespository = doctorRespository;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("== Step1 : Insert the Sample Data");

        Doctor doctor = new Doctor("Dr. Smith");

        Patient patient1 = new Patient("John",30);
        Patient patient2 = new Patient("Alice", 45);
        patient1.setDoctor(doctor);
        patient2.setDoctor(doctor);

        patient1.setMedicalRecord(new MedicalRecord("Allegry to paracetamol"));
        patient2.setMedicalRecord(new MedicalRecord("Allegry to Asthama"));
        patientRespository.saveAll(List.of(patient1, patient2));

        System.out.println("== Step1 : FetchType Demo");
        patientRespository.findById(1L);
        doctorRespository.findById(1L);
    }
}
