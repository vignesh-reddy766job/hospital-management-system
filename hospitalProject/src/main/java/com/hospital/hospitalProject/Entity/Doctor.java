package com.hospital.hospitalProject.Entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "doctor_id")
	private Integer doctorId;
	@Column(name = "name")
	private String name;
	@Column(name = "specialization")
	private String specialization;
	@Column(name = "experience")
	private int experience;
	@Column(name = "email")
	private String email;
	@Column(name = "password")
	private String password;
	@Column(name = "available_time")
	private String availableTime;

	@ManyToOne
	@JoinColumn(name = "hospital_id")
	private Hospital hospital;

	@OneToMany(mappedBy = "doctor")
	private List<Appointment> appointments;

	// Getters and Setters

	public Integer getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Integer doctorId) {
		this.doctorId = doctorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAvailableTime() {
		return availableTime;
	}

	public void setAvailableTime(String availableTime) {
		this.availableTime = availableTime;
	}

	public Hospital getHospital() {
		return hospital;
	}

	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

	public Doctor(Integer doctorId, String name, String specialization, int experience, String email, String password,
			String availableTime, Hospital hospital, List<Appointment> appointments) {
		super();
		this.doctorId = doctorId;
		this.name = name;
		this.specialization = specialization;
		this.experience = experience;
		this.email = email;
		this.password = password;
		this.availableTime = availableTime;
		this.hospital = hospital;
		this.appointments = appointments;
	}

	public Doctor() {

	}

}