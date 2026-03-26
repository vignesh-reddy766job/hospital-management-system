package com.hospital.hospitalProject.Entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "hospitals")
public class Hospital {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "hospital_id")
	private Integer hospitalId;
	@Column(name = "name")
	private String name;
	@Column(name = "location")
	private String location;
	@Column(name = "contact")
	private String contact;
	@Column(name = "opening_time")
	private String openingTime;
	@Column(name = "closing_time")
	private String closingTime;

	@OneToMany(mappedBy = "hospital")
	private List<Doctor> doctors;

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getOpeningTime() {
		return openingTime;
	}

	public void setOpeningTime(String openingTime) {
		this.openingTime = openingTime;
	}

	public String getClosingTime() {
		return closingTime;
	}

	public void setClosingTime(String closingTime) {
		this.closingTime = closingTime;
	}

	public List<Doctor> getDoctors() {
		return doctors;
	}

	public void setDoctors(List<Doctor> doctors) {
		this.doctors = doctors;
	}

	public Hospital(Integer hospitalId, String name, String location, String contact, String openingTime,
			String closingTime, List<Doctor> doctors) {
		super();
		this.hospitalId = hospitalId;
		this.name = name;
		this.location = location;
		this.contact = contact;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.doctors = doctors;
	}

	public Hospital() {

	}
}

// Getters and Setters
