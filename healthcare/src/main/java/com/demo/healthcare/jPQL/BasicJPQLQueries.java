package com.demo.healthcare.jPQL;

import com.demo.healthcare.model.Doctor;
import com.demo.healthcare.model.Gender;
import com.demo.healthcare.model.MedicalRecord;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.MedicalRecordRespository;
import com.demo.healthcare.repository.PatientRespository;
import com.demo.healthcare.repository.PersonRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BasicJPQLQueries implements CommandLineRunner {

    private final DoctorRespository doctorRespository;
    private final PatientRespository patientRespository;
    private final PersonRespository personRespository;
    private final MedicalRecordRespository medicalRecordRespository;

    public BasicJPQLQueries(DoctorRespository doctorRespository,
                            PatientRespository patientRespository,
                            PersonRespository personRespository, MedicalRecordRespository medicalRecordRespository) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
        this.personRespository = personRespository;
        this.medicalRecordRespository = medicalRecordRespository;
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

        patient.setDoctor(doctor);

        MedicalRecord record = new MedicalRecord();
        record.setDiagnosis("Hypertension");
        record.setPatient(patient);
        medicalRecordRespository.save(record);
        patient.setMedicalRecord(record);
        patientRespository.save(patient);
    }
}
