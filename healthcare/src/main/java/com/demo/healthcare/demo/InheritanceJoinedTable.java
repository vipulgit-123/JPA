package com.demo.healthcare.demo;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.model.Person;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.PatientRespository;
import com.demo.healthcare.repository.PersonRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class InheritanceJoinedTable implements CommandLineRunner {

    private DoctorRespository doctorRespository;
    private PatientRespository patientRespository;
    private PersonRespository personRespository;

    public InheritanceJoinedTable(DoctorRespository doctorRespository,
                                  PatientRespository patientRespository,
                                  PersonRespository personRespository) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
        this.personRespository = personRespository;
    }

    @Override
    public void run(String... args) throws Exception {
        Doctor doctor = new Doctor();
        doctor.setName("Dr. Smith");
        doctor.setAge(45);
        doctor.setEmail("smith@hospital.com");
        doctor.setSpecialty("Cardiology");

        doctorRespository.save(doctor);

        Patient patient = new Patient(
                "John Doe",
                "John@gmail.com",
                30,
                Gender.MALE
        );

        patientRespository.save(patient);

        //Query all Person's
        List<Person> people = personRespository.findAll();
        System.out.println("All Person");
        for (Person person : people) {
            System.out.println("- "+person.getName()+" ("+person.getClass().getSimpleName()+")");
        }

        //Using Patient Repository
        Patient fetchedPatient = patientRespository.findById(patient.getId()).get();
        System.out.println(fetchedPatient.getName());

        //Using Doctor Repository
        Doctor fetchedDoctor = doctorRespository.findById(doctor.getId()).get();
        System.out.println(fetchedDoctor.getName());
}
}
