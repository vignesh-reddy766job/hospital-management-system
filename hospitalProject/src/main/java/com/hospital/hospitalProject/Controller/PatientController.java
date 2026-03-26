package com.hospital.hospitalProject.Controller;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hospital.hospitalProject.Entity.Appointment;
import com.hospital.hospitalProject.Entity.Doctor;
import com.hospital.hospitalProject.Entity.Patient;
import com.hospital.hospitalProject.Repository.AppointmentRepository;
import com.hospital.hospitalProject.Repository.DoctorRepository;
import com.hospital.hospitalProject.Service.DoctorService;
import com.hospital.hospitalProject.Service.PatientService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PatientController {

	@Autowired
	private PatientService patientService;

	@Autowired
	private DoctorService doctorService;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private AppointmentRepository appointmentRepository;

	@GetMapping("/")
	public String registerPage() {
		return "register";
	}

	@PostMapping("/register")
	public String registerPatient(Patient patient) {

		patientService.registerPatient(patient);

		return "login";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String loginUser(@RequestParam String email, @RequestParam String password, HttpSession session) {

		Doctor doctor = doctorService.loginDoctor(email, password);

		if (doctor != null) {

			session.setAttribute("loggedDoctor", doctor); // ⭐ important

			return "redirect:/doctor-dashboard";
		}

		Patient patient = patientService.loginPatient(email, password);

		if (patient != null) {

			session.setAttribute("loggedPatient", patient);

			return "redirect:/patientdashboard";
		}

		return "login";
	}

	@GetMapping("/patientdashboard")
	public String dashboard(@RequestParam(value = "selectedDate", required = false) String selectedDate, Model model) {

		List<Doctor> doctors = doctorRepository.findAll();
		List<Appointment> appointments = appointmentRepository.findAll();

		List<String> timeSlots = Arrays.asList("09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30",
				"13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00");

		Map<String, Boolean> bookedSlots = new HashMap<>();

		for (Appointment a : appointments) {

			if (a.getAppointmentTime() == null || a.getAppointmentDate() == null) {
				continue;
			}

			String time = a.getAppointmentTime().toString().substring(0, 5);

			String key = a.getDoctor().getDoctorId() + "_" + a.getAppointmentDate() + "_" + time;

			bookedSlots.put(key, true);
		}

		// ⭐ important
		LocalDate date = (selectedDate != null) ? LocalDate.parse(selectedDate) : LocalDate.now();

		model.addAttribute("selectedDate", date);
		model.addAttribute("doctors", doctors);
		model.addAttribute("timeSlots", timeSlots);
		model.addAttribute("bookedSlots", bookedSlots);

		return "patientdashboard";
	}

	@GetMapping("/doctordashboard")
	public String doctorDashboard(HttpSession session) {

		Doctor doctor = (Doctor) session.getAttribute("loggedDoctor");

		if (doctor == null) {
			return "redirect:/login";
		}

		return "doctordashboard";
	}
}