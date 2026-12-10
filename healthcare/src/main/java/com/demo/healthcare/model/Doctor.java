package com.demo.healthcare.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Doctor extends Person {

/*@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String doctorName;*/

    private String specialty;

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @OneToMany(mappedBy = "doctor",cascade = {CascadeType.REMOVE,CascadeType.MERGE} )
    private List<Patient> patients;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "doctorId")
    private List<Prescription> prescriptions;

    public Doctor() {

    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }

    public Doctor(String doctorName) {
//        this.doctorName = doctorName;
    }

//    public String getDoctorName() {
//        return doctorName;
//    }

//    public void setDoctorName(String doctorName) {
//        this.doctorName = doctorName;
//    }

//    public Long getId() {
//        return id;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
