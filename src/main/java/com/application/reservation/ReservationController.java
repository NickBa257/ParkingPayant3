package com.application.reservation;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.abonnement.Abonnement;
import com.application.abonnement.AbonnementRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ReservationController {
	
	@Autowired
	ReservationRepo reservationrepo;

	@Autowired
	AbonnementRepo abonnementrepo;

	@Autowired
	VehiculeRepo vehiculerepo;

	public ArrayList<Reservation> ListeReservation() {
		return (ArrayList<Reservation>) reservationrepo.findAll();
	}

	public ArrayList<Abonnement> ListeAbonne() {
		return (ArrayList<Abonnement>) abonnementrepo.findAll();
	}

	public ArrayList<Vehicule> ListeVehicule() {
		return (ArrayList<Vehicule>) vehiculerepo.findAll();
	}

	@GetMapping("/reservation")
	public String pageReservation(Model model, HttpServletRequest request) {

		model.addAttribute("tabReservation", ListeReservation());
		model.addAttribute("Reservation", new Reservation());
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("vehicule", new Vehicule());

		model.addAttribute("Path", request.getRequestURI());

		return "Reservation";
	}

	@PostMapping("/Areservation")
	public String AjoutReservation(@ModelAttribute Reservation Reservation, Model model) {
		reservationrepo.save(Reservation);
		return "redirect:/reservation";
	}

	@GetMapping("/MIreservation")
	public String MInitial(@RequestParam long id, Model model,HttpServletRequest request) {

		Reservation r = reservationrepo.findById(id).get();

		model.addAttribute("tabReservation", ListeReservation());
		model.addAttribute("Reservation",r);
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("vehicule", new Vehicule());

		model.addAttribute("Path", request.getRequestURI());

		return "Reservation";
	}

	@PostMapping("/MFreservation")
	public String MFinal(Model model, @ModelAttribute Reservation Reservation) {
		reservationrepo.save(Reservation);
		return "redirect:/reservation";
	}

	@GetMapping("/Sreservation")
	public String SupprimerReservation(@RequestParam long id, Model model) {

		reservationrepo.deleteById(id);

		return "redirect:/reservation";
	}
}
