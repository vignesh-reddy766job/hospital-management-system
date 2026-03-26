package com.hospital.hospitalProject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.hospitalProject.Entity.Patient;
import com.hospital.hospitalProject.Repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientRepository;

	// Register Patient
	public Patient registerPatient(Patient patient) {
		return patientRepository.save(patient);
	}

	// Patient Login
	public Patient loginPatient(String email, String password) {

		Patient patient = patientRepository.findByEmail(email);

		if (patient != null && patient.getPassword().equals(password)) {
			return patient;
		}

		return null;
	}
}