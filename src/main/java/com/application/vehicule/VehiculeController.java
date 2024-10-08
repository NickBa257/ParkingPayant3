package com.application.vehicule;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.application.type.Type;
import com.application.type.TypeRepo;

@Controller
public class VehiculeController {

	@Autowired
	VehiculeRepo vehiculerepo;

	@Autowired
	TypeRepo typerepo;

	public List<Type> ListeType() {
		return typerepo.findAll();
	}

	public List<Vehicule> ListeVehicule(int pg, int size) {
		Pageable pageable = PageRequest.of(pg, size);
		return vehiculerepo.findAll(pageable).getContent();
	}

	@GetMapping("/vehicule")
	public String pageVehicule(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("tabType", ListeType());

		model.addAttribute("Vehicule", new Vehicule());

		model.addAttribute("tabVehicule", ListeVehicule(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeVehicule(page, size).size());

		return "Vehicule";
	}

	@PostMapping("/Avehicule")
	public String AjoutVehicule(@ModelAttribute Vehicule vehicule, RedirectAttributes ra) {

		if (vehicule.getImmatriculation().equals("") || vehicule.getMarque().equals("")
				|| vehicule.getModele().equals("") || vehicule.getType() == null
				|| vehicule.getImmatriculation().equals(" ") || vehicule.getMarque().equals(" ")
				|| vehicule.getModele().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/vehicule";
		}

		vehiculerepo.save(vehicule);
		ra.addFlashAttribute("message", "Vehicule enregistre avec success.");

		return "redirect:/vehicule";
	}

	@GetMapping("/MIvehicule")
	public String MInitial(@RequestParam long id, Model model) {

		Vehicule v = vehiculerepo.findById(id).get();

		int page = 0;
		int size = 5;

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("tabType", ListeType());

		model.addAttribute("Vehicule", v);

		model.addAttribute("tabVehicule", ListeVehicule(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeVehicule(page, size).size());

		return "Vehicule";
	}

	@PostMapping("/MFvehicule")
	public String MFinal(@ModelAttribute Vehicule vehicule, RedirectAttributes ra) {

		if (vehicule.getImmatriculation().equals("") || vehicule.getMarque().equals("")
				|| vehicule.getModele().equals("") || vehicule.getType() == null
				|| vehicule.getImmatriculation().equals(" ") || vehicule.getMarque().equals(" ")
				|| vehicule.getModele().equals(" ")) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");

			return "redirect:/vehicule";
		}

		vehiculerepo.save(vehicule);
		ra.addFlashAttribute("message", "Vehicule modifie avec success.");

		return "redirect:/vehicule";
	}

	@GetMapping("/Svehicule")
	public String SupprimerVehicule(@RequestParam long id, RedirectAttributes ra) {

		Optional<Vehicule> opc = vehiculerepo.findById(id);

		if (opc.isPresent()) {
			vehiculerepo.deleteById(id);
			ra.addFlashAttribute("message", "Vehicule supprime avec success.");
			return "redirect:/vehicule";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelque chose qui n'existe pas!!");

		return "redirect:/vehicule";
	}

	@GetMapping("/RechercheV")
	public List<Vehicule> Recherche(@RequestParam("immatriculation") String immatriculation) {
		return vehiculerepo.Recherche(immatriculation);
	}

}
