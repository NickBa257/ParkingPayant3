package com.application.abonnement;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.client.Client;
import com.application.client.ClientRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AbonnementController {

	@Autowired
	AbonnementRepo abonnementrepo;

	@Autowired
	ClientRepo clientrepo;

	@Autowired
	VehiculeRepo vehiculerepo;

	public ArrayList<Abonnement> ListeAbonnement() {
		return (ArrayList<Abonnement>) abonnementrepo.findAll();
	}

	public ArrayList<Client> ListeClient() {
		return (ArrayList<Client>) clientrepo.findAll();
	}

	public ArrayList<Vehicule> ListeVehicule() {
		return (ArrayList<Vehicule>) vehiculerepo.findAll();
	}

	@GetMapping("/abonnement")
	public String pageAbonnement(Model model, HttpServletRequest request) {

		model.addAttribute("tabAbonnement", ListeAbonnement());
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("tabClient",ListeClient() );
		model.addAttribute("tabVehicule",ListeVehicule() );

		model.addAttribute("Path", request.getRequestURI());

		return "Abonnement";
	}

	@PostMapping("/Aabonnement")
	public String AjoutAbonnement(@ModelAttribute Abonnement Abonnement, Model model) {
		abonnementrepo.save(Abonnement);
		return "redirect:/abonnement";
	}

	@GetMapping("/MIabonnement")
	public String MInitial(@RequestParam long id, Model model) {

		Abonnement a = abonnementrepo.findById(id).get();

		model.addAttribute("tabAbonnement", ListeAbonnement());
		model.addAttribute("Abonnement", a);
		model.addAttribute("tabClient",ListeClient() );
		model.addAttribute("tabVehicule",ListeVehicule() );

		return "Abonnement";
	}

	@PostMapping("/MFabonnement")
	public String MFinal(Model model, @ModelAttribute Abonnement Abonnement) {

		abonnementrepo.save(Abonnement);

		return "redirect:/abonnement";
	}

	@GetMapping("/Sabonnement")
	public String SupprimerAbonnement(@RequestParam long id, Model model) {

		abonnementrepo.deleteById(id);

		return "redirect:/abonnement";
	}

}
