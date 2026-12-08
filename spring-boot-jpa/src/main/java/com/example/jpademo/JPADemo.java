package com.example.jpademo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class JPADemo {
    public static void main(String[] args) {
        SpringApplication.run(JPADemo.class, args);
    }
}


    @Component
class JPAService implements CommandLineRunner {
    @PersistenceContext
    EntityManager entityMAnager;

        @Override
        @Transactional
        public void run(String... args) throws Exception {
            try {
                UserInfo user1 = new UserInfo("Alice", "alice@email.com");
                UserInfo user2 = new UserInfo("Alice", "alice@email.com");

//                entityMAnager.getTransaction().begin();
                entityMAnager.persist(user1);
                entityMAnager.persist(user2);
//                entityMAnager.getTransaction().commit();
                System.out.println("Successfully added user " + user1.getId());
                System.out.println("Successfully added user " + user2.getId());
            } finally {
                entityMAnager.close();
            }
        }
    }
