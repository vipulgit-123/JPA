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
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;
    private final DoctorRespository doctorRespository;
    private final PatientRespository patientRespository;
    private final PersonRespository personRespository;
    private final MedicalRecordRespository medicalRecordRespository;
    private LearnQueries learnQueries;

    private QueryParameter queryParameter;

    public DataInitializer(DoctorRespository doctorRespository,
                           PatientRespository patientRespository,
                           PersonRespository personRespository,
                           MedicalRecordRespository medicalRecordRespository,
                           QueryParameter queryParameter,
                           LearnQueries learnQueries) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
        this.personRespository = personRespository;
        this.medicalRecordRespository = medicalRecordRespository;
        this.queryParameter = queryParameter;
        this.learnQueries = learnQueries;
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



        john.setDoctor(doctor);
//        doctorRespository.save(doctor);
        MedicalRecord record = new MedicalRecord();
        record.setDiagnosis("Hypertension");
        record.setPatient(john);
        medicalRecordRespository.save(record);
        john.setMedicalRecord(record);
        patientRespository.save(john);

        //        queryParameter.run();
        learnQueries.executeQuery(entityManager);

/*        //JPQL Queries  - to trigger the queries we need data and above is the DATA initialization Part.
        System.out.println("---JPQL Queries---");
        List<Patient> patients = entityManager.createQuery(
                "SELECT p From Patient p", Patient.class
        ).getResultList();

        System.out.println("Patient list size: " + patients.size());
        for (Patient p : patients) {
            System.out.println("Patient id: " + p.getId()+" Patient name: " + p.getName());
        }*/

    }
}
