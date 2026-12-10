package com.demo.healthcare.demo;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

//@Component
public class cascadingDemo implements CommandLineRunner {

    private MedicalRecordRespository medicalRecordRespository;
    private PatientRespository patientRespository;
    private DoctorRespository doctorRespository;

    public cascadingDemo(MedicalRecordRespository medicalRecordRespository,
                               PatientRespository patientRespository,
                               DoctorRespository doctorRespository) {
        this.medicalRecordRespository = medicalRecordRespository;
        this.patientRespository = patientRespository;
        this.doctorRespository = doctorRespository;
    }

    @Override
    public void run(String... args) throws Exception {
        Doctor doctor1 = new Doctor("dr Alex");
//        doctorRespository.save(doctor1);
        Doctor doctor2 = new Doctor("dr John");
//        doctorRespository.save(doctor2);

        Patient patient1  =  new Patient("John Doe", 30);
        patient1.setDoctor(doctor1);
//        patientRespository.save(patient1);


        Patient patient2  =  new Patient("Mark Pull", 44);
        patient2.setDoctor(doctor1); //will get error if we normally save the doctors
//      patient2.setDoctor(doctor2);
//      patientRespository.save(patient2); //saving uses multiple transactions

        patientRespository.saveAll(List.of(patient1, patient2));
        // here we are saving both the doctors in the single transacion

        doctor1.setPatients(List.of(patient1, patient2));

//        System.out.println(patient1.getDoctor().getDoctorName());
        System.out.println(doctor1.getPatients().get(0).getName());


        //CascadeRemove
      /*  Doctor doctor = doctorRespository.findById(1L).get();
        doctorRespository.delete(doctor);*/

        //Cascade Merge
        System.out.println("===== Cascade Merge =====");
        Doctor managedDoctor = doctorRespository.findById(1L)
                .orElseThrow();
//        managedDoctor.setDoctorName("Dr Updated");

        Patient managedPatient = patientRespository.findById(1L)
                .orElseThrow();
        managedPatient.setAge(100);

        managedDoctor.setPatients(List.of(managedPatient)); //Establish the relationship

        doctorRespository.save(managedDoctor);
    }
}
