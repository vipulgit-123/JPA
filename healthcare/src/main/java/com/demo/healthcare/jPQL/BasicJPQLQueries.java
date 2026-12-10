package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.MedicalRecord;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.PatientRespository;
import com.demo.healthcare.repository.PersonRespository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class BasicJPQLQueries implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;
    private final DoctorRespository doctorRespository;
    private final PatientRespository patientRespository;
    private final PersonRespository personRespository;
    private final MedicalRecordRespository medicalRecordRespository;

    public BasicJPQLQueries(DoctorRespository doctorRespository,
                            PatientRespository patientRespository,
                            PersonRespository personRespository, MedicalRecordRespository medicalRecordRespository) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
        this.personRespository = personRespository;
        this.medicalRecordRespository = medicalRecordRespository;
    }

    @Override
    public void run(String... args) throws Exception {

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Smith");
        doctor.setAge(45);
        doctor.setEmail("smith@hospital.com");
        doctor.setSpecialty("Cardiology");

        doctorRespository.save(doctor);

        Patient john = new Patient(
                "John Doe",
                "John@gmail.com",
                30,
                Gender.MALE
        );
        Patient alice = new Patient(
                "Alice",
                "Alice@gmail.com",
                44,
                Gender.FEMALE
        );

        patientRespository.save(john);
        patientRespository.save(alice);

//        john.setDoctor(doctor);

        MedicalRecord record = new MedicalRecord();
        record.setDiagnosis("Hypertension");
        record.setPatient(john);
        medicalRecordRespository.save(record);
        john.setMedicalRecord(record);
        patientRespository.save(john);

        //JPQL Queries  - to trigger the queries we need data and above is the DATA initialization Part.
        System.out.println("---JPQL Queries---");
        List<Patient> patients = entityManager.createQuery(
                "SELECT p From Patient p", Patient.class
        ).getResultList();

        System.out.println("Patient list size: " + patients.size());
        for (Patient p : patients) {
            System.out.println("Patient id: " + p.getId()+" Patient name: " + p.getName());
        }

        //Filtering
        List<Patient> malePatients = entityManager.createQuery(
                "SELECT p FROM Patient p where p.gender = :gender",
                Patient.class
        ).setParameter("gender", Gender.MALE).getResultList();

        List<Patient> femalePatients = entityManager.createQuery(
                "SELECT p FROM Patient p where p.gender = "+Gender.FEMALE,
                Patient.class
        ).getResultList();

        System.out.println("Male Patient size: " + malePatients.size());
        for (Patient p : malePatients) {
            System.out.println("Patient id: " + p.getId()+" Patient name: " + p.getName());
        }

        System.out.println("Female Patient size: " + femalePatients.size());
        for (Patient p : femalePatients) {
            System.out.println("Patient id: " + p.getId()+" Patient name: " + p.getName());
        }

    }
}
