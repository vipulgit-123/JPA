package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

//@Component
public class LearnQueries {

    @Autowired
    private PatientJpqlRespository patientJpqlRespository;

    @Autowired
    private DoctorRespository doctorRespository;

    public void executeQuery(EntityManager entityManager){
/*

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
*/

/*        List<Patient> innerJoin = patientJpqlRespository.findPatientWithDoctor("Cardiology");
        innerJoin.forEach(patient->{
            System.out.println("inner Join: " +patient.getName());
        });

        List<Patient> leftJoin = patientJpqlRespository.findPatientWithoutDoctor();
        leftJoin.forEach(patient->{
            System.out.println("inner Join: " +patient.getName());
        });

        List<Patient> JoinFetch = patientJpqlRespository.findPatientWithoutDoctorJoinFetch();
        JoinFetch.forEach(patient->{
            System.out.println("Join Fetch Data");
            System.out.println("Patient Name : " +patient.getName());
            System.out.println("Doctor Name " + patient.getDoctor().getName());
        });
*/

/*        System.out.println("Aggregation Data");
        List<Object[]> agrregation = doctorRespository.countOfPatientsBySpecialization("Cardiology");
        for (Object[] row : agrregation) {
            String spec  = (String) row[0];
            Long patientCount = (Long) row[1];
            System.out.println("Specialization: " + spec+" | Patients: "+patientCount);
        }

            List<Object[]> resultsAgeAvg = patientJpqlRespository.averageAgeByGender();
        for (Object[] row : resultsAgeAvg) {
            Gender gender  = (Gender) row[0];
            Double avgAge = (Double) row[1];
            System.out.println("Gender: " + gender+" | Patients: "+avgAge);
        }*/

      /*  //Bulk Update
        int count  = patientJpqlRespository.bulkIncreaseAge();
        System.out.println("Bulk update Done : "+count);

        int deleteCount = patientJpqlRespository.bulkDelete(32);
        System.out.println("Delete Done : "+deleteCount);*/

        List<patientDTO> patientDTOS = patientJpqlRespository.getPatientDTO();
        patientDTOS.forEach(System.out::println);

        //Named Queries
        System.out.println("named Queries");
        List<Patient> patientList = entityManager.createNamedQuery("Patient.findByNameStartingWith",  Patient.class)
                .setParameter("prefix","J%")
                .getResultList();

        patientList.forEach(patient -> {
            System.out.println("named Queries : "+patient.getName());
        });
    }
}
