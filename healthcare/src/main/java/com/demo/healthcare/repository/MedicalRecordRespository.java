package com.demo.healthcare.repository;

import com.demo.healthcare.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalRecordRespository extends JpaRepository<MedicalRecord, Long> {
}
