package com.hospital.hospitalProject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.hospitalProject.Entity.Doctor;
import com.hospital.hospitalProject.Repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	private DoctorRepository doctorRepository;

	// Doctor Login
	public Doctor loginDoctor(String email, String password) {

		Doctor doctor = doctorRepository.findByEmail(email);

		if (doctor != null && doctor.getPassword().equals(password)) {
			return doctor;
		}

		return null;
	}

	// Get All Doctors
	public List<Doctor> getAllDoctors() {
		return doctorRepository.findAll();
	}
}