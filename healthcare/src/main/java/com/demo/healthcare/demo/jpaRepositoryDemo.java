package com.demo.healthcare.demo;

import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class jpaRepositoryDemo implements CommandLineRunner {

    private final PatientRespository patientRespository;

    public jpaRepositoryDemo(PatientRespository patientRespository) {
        this.patientRespository = patientRespository;
    }

    @Override
    public void run(String... args) throws Exception {
        //saving patients
        Patient patient1 = new Patient("John Doe", 30);
        Patient patient2 = new Patient("Peter Quill", 42);
        patientRespository.save(patient1);
        patientRespository.save(patient2);

        //finding Patients
        patientRespository.findAll().forEach(
                patient -> System.out.println(
                        "Patient: " +patient.getName() +", Age: " + patient.getAge()+", iD: "+patient.getId())
        );

       /* List<Patient> patientList = patientRespository.findAll();
        for (Patient patient : patientList) {
            System.out.println("Patient: " +patient.getName() +", Age: " + patient.getAge()+", iD: "+patient.getId());
        }*/

        //findingBYId
        Patient patient = patientRespository.findById(1L).get();
        System.out.println("Patient found with id: 1 " +patient.getName() +", Age: " + patient.getAge());

        //Update
        Patient patientID2 = patientRespository.findById(2L).get();
        patientID2.setName("Peter Quill Updated");
        patientRespository.save(patientID2);
        System.out.println("Patient found with id: 2 " +patientID2.getName() +", Age: " + patientID2.getAge());

        //checks whether the id presents?
        System.out.println(patientRespository.existsById(2L));
        System.out.println(patientRespository.existsById(1L));;

        //delete
        Patient patientId1 = patientRespository.findById(1L).get();
        patientRespository.delete(patientId1);

        //check after the deletion
        System.out.println(patientRespository.existsById(1L));

    }
}
