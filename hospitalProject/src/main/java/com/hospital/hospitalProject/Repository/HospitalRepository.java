package com.hospital.hospitalProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospitalProject.Entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Integer> {

}
