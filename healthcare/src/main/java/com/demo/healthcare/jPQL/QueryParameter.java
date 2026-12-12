package com.demo.healthcare.jPQL;


import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;


//@Component
@Order(2)
public class QueryParameter implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;

    private final PatientJpqlRespository patientJpqlRespository;

    public QueryParameter(PatientJpqlRespository patientJpqlRespository) {
        this.patientJpqlRespository = patientJpqlRespository;
    }

    @Override
    public void run(String... args) throws Exception {

/*        //Named
        TypedQuery<Patient> typedQuery = entityManager.createQuery(
                "select  p from  Patient p where p.name =:name"
                , Patient.class
        );
        typedQuery.setParameter("name", "John Doe");
        System.out.println("--Size-- : "+typedQuery.getResultList().size());*/

        //Positional
/*
        TypedQuery<Patient> typedQuery = entityManager.createQuery(
                "select  p from  Patient p where p.name =?1" +
                        "AND p.gender=?2"
                ,Patient.class
        );
        typedQuery.setParameter(1, "John Doe");
        typedQuery.setParameter(2, Gender.MALE);
        System.out.println("--Size-- : "+typedQuery.getResultList().size());
*/


        //Using Repository
/*        List<Patient> patients = patientJpqlRespository.findByName("John Doe");
        System.out.println("--Size-- : "+patients.size());*/

 /*       List<Patient> patients = patientJpqlRespository.findByNameAndGender("John Doe", Gender.MALE);
        System.out.println("--Size-- : "+patients.size());

        System.out.println("ExistByEmail : "+patientJpqlRespository.existsByEmail("John@gmail.com"));

        System.out.println("ExistByEmail : "+patientJpqlRespository.countByAge(30));*/
    }

}
