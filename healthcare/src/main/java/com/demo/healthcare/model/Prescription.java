package com.demo.healthcare.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@IdClass(PrescriptionId.class)
public class Prescription {

   /* @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;*/

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_Id", nullable = false)
    private Doctor doctorId;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_Id", nullable = false)
    private Patient patientId;

    @ManyToMany
    @JoinTable(
            name = "prescription_medicines",
            joinColumns = {
                    @JoinColumn(name = "prescription_doctor_id",
                    referencedColumnName = "doctor_id"),
                    @JoinColumn(name = "prescription_patient_id",
                            referencedColumnName = "patient_id")
            },
            inverseJoinColumns = @JoinColumn(name = "medicine_id")
    )
    private List<Medicines> medicines;

    public List<Medicines> getMedicines() {
        return medicines;
    }

    public void setMedicines(List<Medicines> medicines) {
        this.medicines = medicines;
    }

    public Doctor getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Doctor doctorId) {
        this.doctorId = doctorId;
    }

    public Patient getPatientId() {
        return patientId;
    }

    public void setPatienId(Patient patientId) {
        this.patientId = patientId;
    }
}
