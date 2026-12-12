package com.demo.healthcare.repository;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public interface DoctorRespository extends JpaRepository<Doctor, Long> {
    //Aggregation
/*
    Count() -  total number of rows
    Sum() - sum of numeric values
    Avg() -  Average Value
    Max() - Maximum values
    Min() - minimum values
    */

 /*   @Query("SELECT d.specialty, COUNT(p) FROM Doctor d JOIN d.patients p "+
            "WHERE d.specialty = ?1 GROUP BY d.specialty")
    List<Object[]> countOfPatientsBySpecialization(String speciality);*/



}
