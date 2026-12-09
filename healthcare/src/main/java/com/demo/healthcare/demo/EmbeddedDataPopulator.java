package com.demo.healthcare.demo;

import com.demo.healthcare.model.Address;
import com.demo.healthcare.model.Patient;
import com.demo.healthcare.repository.DoctorRespository;
import com.demo.healthcare.repository.PatientRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class EmbeddedDataPopulator implements CommandLineRunner {

    private final PatientRespository patientRespository;
    private final DoctorRespository doctorRespository;

    public EmbeddedDataPopulator(DoctorRespository doctorRespository, PatientRespository patientRespository) {
        this.doctorRespository = doctorRespository;
        this.patientRespository = patientRespository;
    }

    @Override
    public void run(String... args) throws Exception {

        Address address = new Address("101 Main Street","Lucknow","Uttarpradesh","200412");
        Patient patient = new Patient("John Doe",45);
        patient.setAddress(address);
        patientRespository.save(patient);
    }
}
