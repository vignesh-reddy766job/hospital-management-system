package com.hospital.hospitalProject.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospitalProject.Entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
	List<Appointment> findByDoctorDoctorId(int doctorId);

	List<Appointment> findByPatientPatientId(int patientId);

	List<Appointment> findByDoctorDoctorIdAndAppointmentDate(Integer doctorId, LocalDate appointmentDate);

	Optional<Appointment> findByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(Long doctorId,
			LocalDate appointmentDate, LocalTime appointmentTime);

	boolean existsByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(Integer integer, LocalDate appointmentDate,
			LocalTime appointmentTime);

	List<Appointment> findByDoctorDoctorIdOrderByAppointmentDateDesc(Integer doctorId);

}
