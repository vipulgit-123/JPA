package com.demo.healthcare.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
//@IdClass(PrescriptionId.class)
public class Prescription {

   /* @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;*/

    @EmbeddedId
    private PrescriptionId prescriptionId;


    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "doctor_Id", nullable = false)
    @MapsId("doctorId")
    private Doctor doctorId;


    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "patient_Id", nullable = false)
    @MapsId("patientId")
    private Patient patientId;

    @ManyToMany(fetch = FetchType.EAGER)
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

    private String notes;

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setPatientId(Patient patientId) {
        this.patientId = patientId;
    }


    public Prescription(Doctor doctorId, Patient patientId, List<Medicines> medicines) {
        this.prescriptionId  = new PrescriptionId(doctorId.getId(),  patientId.getId());
        this.doctorId = doctorId;
        this.medicines = medicines;
        this.patientId = patientId;
    }

    public Prescription() {

    }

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
