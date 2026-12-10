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
public class JPARelationshipDemo implements CommandLineRunner {

    private MedicalRecordRespository medicalRecordRespository;
    private PatientRespository patientRespository;
    private DoctorRespository doctorRespository;

    public JPARelationshipDemo(MedicalRecordRespository medicalRecordRespository,
                               PatientRespository patientRespository,
                               DoctorRespository doctorRespository) {
        this.medicalRecordRespository = medicalRecordRespository;
        this.patientRespository = patientRespository;
        this.doctorRespository = doctorRespository;
    }

    @Override
    public void run(String... args) throws Exception {

        //Many to One and One TO Many

        Doctor doctor1 = new Doctor("dr Alex");
        Doctor doctor2 = new Doctor("dr John");
        doctorRespository.save(doctor1);
        doctorRespository.save(doctor2);

        Patient patient1  =  new Patient("John Doe", 30);
        patient1.setDoctor(doctor1);
        patientRespository.save(patient1);


        Patient patient2  =  new Patient("Mark Pull", 44);
        patient2.setDoctor(doctor1);
        patientRespository.save(patient2);

        doctor1.setPatients(List.of(patient1, patient2));
        doctor2.setPatients(List.of(patient1, patient2));

//        System.out.println(patient1.getDoctor().getDoctorName());
        System.out.println(doctor1.getPatients().get(0).getName());
        System.out.println(doctor2.getPatients().get(0).getName());

    }

/*    @Override
    public void run(String... args) throws Exception {

//        One and One and Bidirectional
        MedicalRecord medicalRecord = new MedicalRecord("Fever");

        medicalRecordRespository.save(medicalRecord);

        Patient patient = new Patient("John Doe", 30);
        patient.setMedicalRecord( medicalRecord);
        patientRespository.save(patient);

        //Accessing data
        System.out.println("Patient's Records: "+patient.getId()+" : "+patient.getName()+" : "
        +patient.getMedicalRecord().getDiagnosis());

        MedicalRecord fetchedMedicalRecord = medicalRecordRespository
                .findById(medicalRecord.getId())
                .orElseThrow();
        System.out.println("Medical Records : "+fetchedMedicalRecord
                .getPatient()
                 .getName());
    }*/


}
