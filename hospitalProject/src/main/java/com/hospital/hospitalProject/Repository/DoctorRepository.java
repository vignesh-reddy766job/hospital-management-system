package com.hospital.hospitalProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospitalProject.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	Doctor findByEmail(String email);

}
