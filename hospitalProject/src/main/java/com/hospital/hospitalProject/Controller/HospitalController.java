package com.hospital.hospitalProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hospital.hospitalProject.Entity.Appointment;
import com.hospital.hospitalProject.Entity.Doctor;
import com.hospital.hospitalProject.Repository.AppointmentRepository;
import com.hospital.hospitalProject.Repository.DoctorRepository;

@Controller
public class HospitalController {

	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	@GetMapping("/dashboard")
	public String dashboard(Model model) {

		List<Doctor> doctors = doctorRepository.findAll();
		List<Appointment> appointments = appointmentRepository.findAll();

		model.addAttribute("doctors", doctors);
		model.addAttribute("appointments", appointments);

		return "dashboard";
	}
}