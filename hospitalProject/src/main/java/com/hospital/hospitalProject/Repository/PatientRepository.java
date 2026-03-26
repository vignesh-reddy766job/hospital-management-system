package com.hospital.hospitalProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospitalProject.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
	Patient findByEmail(String email);

}
