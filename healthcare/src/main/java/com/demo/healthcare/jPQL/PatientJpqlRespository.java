package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface PatientJpqlRespository extends JpaRepository<Patient, Long> {

/*    @Query("select  p from  Patient p where p.name =:name")
    List<Patient> findByName(@Param("name") String name);*/


/*    @Query("select  p from  Patient p where p.name =?1 and p.gender = ?2")
    List<Patient> findByNameAndGender(String name, Gender gender);

    boolean existsByEmail(String email);

    int countByAge(int age);*/

    //<> >< <= >=
/*    @Query("select  p from  Patient p where p.age > :minAge")
    List<Patient> findOlderThan(@Param("minAge") int age);

    //Pattern mapping
    @Query("select  p from  Patient p where p.name LIKE :prefix")
    List<Patient> findByNameStartingWith(@Param("prefix") String prefix);

    @Query("SELECT p FROM Patient p WHERE p.name NOT LIKE :prefix")
    List<Patient> findByNameNotStartingWith(@Param("prefix") String prefix);*/

    //FindByGenders
/*    @Query("select  p from  Patient p where p.gender in :genders")
    List<Patient> findPatientByGender(@Param("genders") List<Gender> genders);*/
//    List<Patient> findPatientByGender(Gender gender);

//FindBy Range
 /*   @Query("select  p from  Patient p where p.age between :start and :end")
    List<Patient> findAgeRange(@Param("start") int start,
                               @Param("end") int end);*/

    //Unassigned patients
/*    @Query("select  p from  Patient p where p.doctor is null")
    List<Patient> findUnassignedPatients();*/

    //Sorting Results
/*    @Query("select  p from  Patient p ORDER BY p.age asc")
    List<Patient> sortByAge();

    @Query("select  p from  Patient p ORDER BY p.age desc")
    List<Patient> sortByAgeDsc();

    @Query("select  p from  Patient p where p.gender= ?1 ORDER BY p.age desc")
    List<Patient> findByGenderSortByAge(Gender gender);*/

/*    //Joins
    @Query("select  p from  Patient p Inner JOIN p.doctor d where d.specialty = :spec")
    List<Patient> findPatientWithDoctor(@Param("spec") String specialty );

    //LeftJoins
    @Query("select  p from  Patient p LEFT JOIN p.doctor d")
    List<Patient> findPatientWithoutDoctor();

    //JoinFetch
    @Query("select  p from  Patient p JOIN fetch p.doctor d")
    List<Patient> findPatientWithoutDoctorJoinFetch();
    //prevent the loading of list of patients then Accessing the Doctors.
    */

/*    //Aggregation
    @Query("SELECT p.gender, AVG(p.age) from Patient p group by p.gender")
    List<Object[]> averageAgeByGender();*/

/*    //Bulk Update
    @Modifying
    @Transactional
    @Query("update Patient p set p.age = p.age +1")
    int bulkIncreaseAge();

    //Bulk Delete
    @Modifying
    @Transactional
    @Query("delete from Patient p where p.age < ?1")
    int bulkDelete(int age);*/

    @Query("select NEW com.demo.healthcare.jPQL.patientDTO(p.age, p.name) FROM Patient p")
    List<patientDTO> getPatientDTO();

}
