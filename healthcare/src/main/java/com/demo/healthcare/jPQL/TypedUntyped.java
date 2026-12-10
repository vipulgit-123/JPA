package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.PatientRespository;
import com.demo.healthcare.repository.PersonRespository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class TypedUntyped implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;
    private final DoctorRespository doctorRespository;
    private final PatientRespository patientRespository;
    private final PersonRespository personRespository;
    private final MedicalRecordRespository medicalRecordRespository;

    public TypedUntyped(DoctorRespository doctorRespository,
                        PatientRespository patientRespository,
                        PersonRespository personRespository, MedicalRecordRespository medicalRecordRespository) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
        this.personRespository = personRespository;
        this.medicalRecordRespository = medicalRecordRespository;
    }

    @Override
    public void run(String... args) throws Exception {

        //TypedQuery
        TypedQuery<Patient> typedQuery = entityManager.createQuery(
                "select  p from  Patient p", Patient.class
        );

        List<Patient> patients = typedQuery.getResultList();

        //UnTyped
        Query query = entityManager.createQuery(
                "select p from Patient p"
        );
        List<Patient> patientList = query.getResultList();


    }
}
