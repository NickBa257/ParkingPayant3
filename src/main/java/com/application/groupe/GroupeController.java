package com.application.groupe;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GroupeController {

	@Autowired
	GroupeRepo grouperepo;

	public ArrayList<Groupe> ListeGroupe() {
		
		//Pageable pageable = PageRequest.of(pg, size);
		
		return (ArrayList<Groupe>) grouperepo.findAll();
	}

	@GetMapping("/groupe")
	public String pageGroupe(Model model) {

		model.addAttribute("Groupe", new Groupe());
		model.addAttribute("tabGroupe", ListeGroupe());

		return "Groupe";
	}

	@PostMapping("/Agroupe")
	public String AjoutGroupe(@ModelAttribute Groupe groupe, RedirectAttributes ra) {

		if (groupe.getDesignation().equals("") || groupe.getDesignation().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez le champ de Designation!");
			return "redirect:/groupe";
		}

	   grouperepo.save(groupe);
	   
		ra.addFlashAttribute("message", "Groupe enregistre avec success.");

		return "redirect:/groupe";
		
	}

	@GetMapping("/MIgroupe")
	public String MInitial(@RequestParam int id, Model model) {

		Groupe g = grouperepo.findById(id).get();

		model.addAttribute("Groupe", g);
		model.addAttribute("tabGroupe", ListeGroupe());

		return "Groupe";
	}

	@PostMapping("/MFgroupe")
	public String MFinal(@ModelAttribute Groupe groupe, RedirectAttributes ra) {

		if (groupe.getDesignation().equals("") || groupe.getDesignation().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez le champ de Designation!");
			return "redirect:/groupe";
		}

	   grouperepo.save(groupe);
	   
		ra.addFlashAttribute("message", "Groupe modifie avec success.");

		return "redirect:/groupe";
		
	}

	@GetMapping("/Sgroupe")
	public String SupprimerGroupe(@RequestParam int id, RedirectAttributes ra) {

		Optional<Groupe> opc = grouperepo.findById(id);

		if (opc.isPresent()) {
			grouperepo.deleteById(id);
			ra.addFlashAttribute("message", "Groupe supprime avec success.");
			return "redirect:/groupe";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer un groupe  qui n'existe pas!!");

		return "redirect:/groupe";
	}

}
