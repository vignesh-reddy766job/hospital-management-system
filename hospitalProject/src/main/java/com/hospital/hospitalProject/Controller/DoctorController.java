package com.hospital.hospitalProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hospital.hospitalProject.Entity.Appointment;
import com.hospital.hospitalProject.Entity.Doctor;
import com.hospital.hospitalProject.Repository.AppointmentRepository;
import com.hospital.hospitalProject.Service.DoctorService;
import com.hospital.hospitalProject.Service.PatientService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private PatientService patientService;

	@GetMapping("/doctor/login")
	public String doctorLoginPage() {
		return "doctor-login";
	}

	@GetMapping("/doctor-dashboard")
	public String doctorDashboard(HttpSession session, Model model) {

		Doctor doctor = (Doctor) session.getAttribute("loggedDoctor");

	//	System.out.println("Doctor in session: " + doctor);

		if (doctor == null) {
			return "redirect:/login";
		}

		Integer doctorId = doctor.getDoctorId();

		List<Appointment> appointments = appointmentRepository.findByDoctorDoctorIdOrderByAppointmentDateDesc(doctorId);

		model.addAttribute("doctor", doctor);
		model.addAttribute("appointments", appointments);

		return "doctordashboard";
	}
}