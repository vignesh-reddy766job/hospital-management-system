package com.hospital.hospitalProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hospital.hospitalProject.Entity.Appointment;
import com.hospital.hospitalProject.Entity.Patient;
import com.hospital.hospitalProject.Service.AppointmentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;

	@PostMapping("/book-appointment")
	public String bookAppointment(Appointment appointment, HttpSession session, RedirectAttributes redirectAttributes) {

		Patient patient = (Patient) session.getAttribute("loggedPatient");

		if (patient == null) {
			return "redirect:/login";
		}

		appointment.setPatient(patient);
		appointment.setStatus("PENDING");

		boolean booked = appointmentService.bookAppointment(appointment);

		if (!booked) {
			redirectAttributes.addFlashAttribute("error", "Slot already booked");
		}
		redirectAttributes.addFlashAttribute("success", "Your appointment was booked successfully ✅");
		return "redirect:/patientdashboard";
	}
}