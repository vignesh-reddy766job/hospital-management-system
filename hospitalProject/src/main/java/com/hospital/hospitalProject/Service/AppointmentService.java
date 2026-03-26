package com.hospital.hospitalProject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.hospitalProject.Entity.Appointment;
import com.hospital.hospitalProject.Repository.AppointmentRepository;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentRepository appointmentRepository;

	// Book Appointment
	public boolean bookAppointment(Appointment appointment) {

		boolean exists = appointmentRepository.existsByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(
				appointment.getDoctor().getDoctorId(), appointment.getAppointmentDate(),
				appointment.getAppointmentTime());

		if (exists) {
			return false;
		}

		appointmentRepository.save(appointment);
		return true;

	}

	// Doctor appointments
	public List<Appointment> getDoctorAppointments(int doctorId) {
		return appointmentRepository.findByDoctorDoctorId(doctorId);
	}

	// Patient appointments
	public List<Appointment> getPatientAppointments(int patientId) {
		return appointmentRepository.findByPatientPatientId(patientId);
	}

}