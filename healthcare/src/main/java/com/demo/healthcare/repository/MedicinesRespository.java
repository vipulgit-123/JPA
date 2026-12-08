package com.demo.healthcare.repository;

import com.demo.healthcare.model.Medicines;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicinesRespository extends JpaRepository<Medicines, Long> {
}
