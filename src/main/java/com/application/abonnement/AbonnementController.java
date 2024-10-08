package com.application.abonnement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.client.Client;
import com.application.client.ClientRepo;
import com.application.place.Place;
import com.application.place.PlaceRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

@Controller
public class AbonnementController {

	@Autowired
	AbonnementRepo abonnementrepo;

	@Autowired
	ClientRepo clientrepo;

	@Autowired
	VehiculeRepo vehiculerepo;

	@Autowired
	PlaceRepo placeRepo;

	public List<Abonnement> ListeAbonnement() {
		return abonnementrepo.findAll();
	}

	public List<Client> ListeClient() {
		return  clientrepo.findAll();
	}

	public List<Vehicule> ListeVehicule() {
		return vehiculerepo.findAll();
	}
	
	public List<Place> ListePlace() {
		return  placeRepo.placesDisponibles();
	}

	@GetMapping("/abonnement")
	public String pageAbonnement(Model model) {

		model.addAttribute("tabAbonnement", ListeAbonnement());
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("tabClient", ListeClient());
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("tabPlace", ListePlace());

		return "Abonnement";
	}

	@PostMapping("/Aabonnement")
	public String AjoutAbonnement(@RequestParam("client") String clientNom,
			@RequestParam("vehicule") String vehiculeNom, @RequestParam("place") String place,
			@RequestParam("periode") int periode) {

		Client c = clientrepo.ChercherParNom(clientNom);
		Vehicule v = vehiculerepo.ChercherParImmatriculation(vehiculeNom);
		Place p = placeRepo.recherchePlaceParDesignation(place);

		if (c == null || v == null || p == null) {
			return "redirect:/abonnement";
		}

		Abonnement ab = new Abonnement(v, c, periode, p);

		abonnementrepo.save(ab);

		return "redirect:/abonnement";
	}

	@GetMapping("/MIabonnement")
	public String MInitial(@RequestParam long id, Model model) {

		Abonnement a = abonnementrepo.findById(id).get();

		model.addAttribute("tabAbonnement", ListeAbonnement());
		model.addAttribute("Abonnement", a);
		model.addAttribute("tabClient", ListeClient());
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("tabPlace", ListePlace());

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
