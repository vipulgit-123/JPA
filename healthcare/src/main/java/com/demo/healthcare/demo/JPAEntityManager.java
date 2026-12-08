package com.demo.healthcare.demo;

import com.demo.healthcare.model.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

//@Component
public class JPAEntityManager implements CommandLineRunner {

    @PersistenceContext
    EntityManager entityManager;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
 /*
       Patient patient = new Patient("John Doe", 30);
       entityManager.persist(patient);

       System.out.println("Is managed: "+entityManager.contains(patient));
       //detach()
       entityManager.detach(patient);
       //contains()
       System.out.println("Is managed[After Detached]: "+entityManager.contains(patient));
       System.out.println("Patient persisted: " + patient);
       patient.setName("John Doe updated");
       patient.setAge(60);
   */
        /*   //Finding Patients
        Patient patient1 = new Patient("John Doe", 30);
        entityManager.persist(patient1);

        entityManager.detach(patient1);
        Patient FindPatient1 = entityManager.find(Patient.class, 1l);
        System.out.println(FindPatient1.getId()+" "+FindPatient1.getName()+" "+FindPatient1.getAge());

        Patient FindPatient2 = entityManager.find(Patient.class, 2l);
        System.out.println(FindPatient2.getId()+" "+FindPatient2.getName()+" "+FindPatient2.getAge());*/

/*        //getReference()
        Patient patientPrpxy = entityManager.getReference(Patient.class, 1L);
        System.out.println("Got PROXY: " + patientPrpxy.getId());
        System.out.println("Got PROXY: " + patientPrpxy.getId()+" "+patientPrpxy.getName()+" "+patientPrpxy.getAge());*/

/*        //merge
        Patient patient = new Patient("John Doe", 30);
        entityManager.persist(patient);

        patient.setName("Jane Doe updated");
        entityManager.detach(patient);

        System.out.println("Is Managed? " + entityManager.contains(patient));

        Patient mergedPatient = entityManager.merge(patient);
        System.out.println("Is Managed? " + entityManager.contains(mergedPatient));
        mergedPatient.setName("Managed Name");
        patient.setName("Not managed Name");

        Patient patient2  = new Patient("Mark wood", 40);
        entityManager.merge(patient2);

        Patient patient3  = entityManager.find(Patient.class, 1L);
        patient3.setAge(55);
        entityManager.merge(patient3);*/

   /*     //remove
        Patient patient = new Patient("John Doe", 30);
        entityManager.persist(patient);
     // entityManager.detach(patient);//IllegalArgumentException
        entityManager.remove(patient);
    }*/
/*

        //flush and clear
        Patient patient = new Patient("John Doe", 30);
        entityManager.persist(patient);
        patient.setName("John Doe updated");
        entityManager.flush();
        patient.setAge(55);

        entityManager.clear();

        patient.setName("John Doe updated2");
*/

        //refresh
        Patient patient = new Patient("John Doe", 30);
        entityManager.persist(patient);
        patient.setName("John Doe updated");
        entityManager.refresh(patient);
        patient.setAge(55);
    }
}
