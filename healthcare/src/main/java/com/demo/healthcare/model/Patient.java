package com.demo.healthcare.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NamedQuery(
        name="Patient.findByNameStartingWith",
        query="select  p from  Patient p where p.name LIKE :prefix"
)
public class Patient extends Person{

    @Transient
    private String ageGroup;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="Medical_Record")
    private MedicalRecord medicalRecord;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "doctor_Id")
    private Doctor doctor;

    @Embedded
    private Address address;

    @Lob
    private byte[] profileImage;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "patientId")
    private List<Prescription> prescriptions;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

//    @Version
//    private int version;

    public byte[] getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(byte[] profileImage) {
        this.profileImage = profileImage;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient(String name, String email,int age, Gender gender) {
        super(name, age, email);
        this.gender = gender;
    }

    public Patient(String name, int age) {
//        this.age = age;
//        this.name = name;
        this.ageGroup = calculateAgeGroup(age);
    }

    public Patient() {

    }

//    public int getAge() {
//        return age;
//    }

    public void setAge(int age) {
//        this.age = age;
        this.ageGroup = calculateAgeGroup(age);
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

//    public Long getId() {
//        return id;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }

//    public String getName() {
//        return name;
//    }

//    public void setName(String name) {
//        this.name = name;
//    }

    private String calculateAgeGroup(int age){
        if(age <=12)return "Child";
        else if(age <=19)return "Teen";
        else if(age <=59)return "Adult";
        else return "Aged";
    }


}
