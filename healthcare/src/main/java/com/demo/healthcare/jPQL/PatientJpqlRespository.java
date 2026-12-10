package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientJpqlRespository extends JpaRepository<Patient, Long> {

/*    @Query("select  p from  Patient p where p.name =:name")
    List<Patient> findByName(@Param("name") String name);*/

    @Query("select  p from  Patient p where p.name =?1 and p.gender = ?2")
    List<Patient> findByNameAndGender(String name, Gender gender);

    boolean existsByEmail(String email);

    int countByAge(int age);
}
