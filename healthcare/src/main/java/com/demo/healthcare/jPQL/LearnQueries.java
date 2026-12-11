package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LearnQueries {

    @Autowired
    private PatientJpqlRespository patientJpqlRespository;

    public void executeQuery(EntityManager entityManager){

        List<Patient> olderPatients = patientJpqlRespository.findOlderThan(30);
        olderPatients.forEach(patient->{
            System.out.println("Older Patient than 30: " +patient.getAge()+" - "+patient.getId()+ " - "+patient.getName()+" - "+patient.getGender());
        });

        List<Patient> nameMatchOfPatient = patientJpqlRespository.findByNameStartingWith("J%");
        nameMatchOfPatient.forEach(patient->{
            System.out.println("Name Match : " +patient.getName());
        });

        List<Patient> genderMatchOfPatient = patientJpqlRespository.findPatientByGender(List.of(Gender.FEMALE,Gender.MALE,Gender.OTHER));
        genderMatchOfPatient.forEach(patient->{
            System.out.println("Gender Match : " +patient.getName());
        });


        List<Patient> ageRange = patientJpqlRespository.findAgeRange(32,77);
        ageRange.forEach(patient->{
            System.out.println("Age Range Match : " +patient.getName());
        });


        List<Patient> unassignedpatients = patientJpqlRespository.findUnassignedPatients();
        unassignedpatients.forEach(patient->{
            System.out.println("UnAssigned Patients. : " +patient.getName());
        });

        List<Patient> sortAsc = patientJpqlRespository.sortByAge();
        sortAsc.forEach(patient->{
            System.out.println("Sorted Data Asc: " +patient.getName());
        });

        List<Patient> sortDsc = patientJpqlRespository.sortByAgeDsc();
        sortDsc.forEach(patient->{
            System.out.println("Sorted Data Dsc: " +patient.getName());
        });

        List<Patient> sortAndFilter = patientJpqlRespository.findByGenderSortByAge(Gender.FEMALE);
        sortAndFilter.forEach(patient->{
            System.out.println("Sorted Data Dsc: " +patient.getName());
        });

        List<Patient> innerJoin = patientJpqlRespository.findPatientWithDoctor();
        innerJoin.forEach(patient->{
            System.out.println("inner Join: " +patient.getName());
        });



    }
}
