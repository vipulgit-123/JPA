package com.demo.healthcare;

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
       Patient patient = new Patient("John Doe", 30);
       entityManager.persist(patient);
        System.out.println("Patient persisted: " + patient);
    }
}
