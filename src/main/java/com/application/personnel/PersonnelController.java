package com.application.personnel;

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

import com.application.groupe.Groupe;
import com.application.groupe.GroupeRepo;

import jakarta.servlet.http.HttpSession;

@Controller
public class PersonnelController {

	@Autowired
	PersonnelRepo personnelrepo;

	Personnel personnel;

	@Autowired
	GroupeRepo grouperepo;

	@Autowired
	HttpSession session;

	public List<Groupe> ListeGroupe() {
		return  grouperepo.findAll();
	}

	public List<Personnel> ListePersonnel(int pg, int size) {

		Pageable pageable = PageRequest.of(pg, size);

		return personnelrepo.findAll(pageable).getContent();
	}

	@GetMapping("/personnel")
	public String pagePersonnel(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (session.getAttribute("Personnel") != null) {

			personnel = (Personnel) session.getAttribute("Personnel");

			model.addAttribute("Personnel", personnel);
			return "Personnel";
		}


		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("tabPersonnel",ListePersonnel(page,size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListePersonnel(page,size).size());
		model.addAttribute("Personnel", new Personnel());

		return "Personnel";
	}

	@PostMapping("/Apersonnel")
	public String AjoutPersonnel(@ModelAttribute Personnel personnel, RedirectAttributes ra) {

		if (personnel.getNom().equals("") || personnel.getNU().equals("") || personnel.getMDP().equals("")
				|| personnel.getGroupe().getId() == 0 || personnel.getNom().equals(" ") || personnel.getNU().equals(" ")
				|| personnel.getMDP().equals(" ") || personnel.getGroupe().getId() == 0) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");

			return "redirect:/personnel";
		}

		personnelrepo.save(personnel);

		ra.addFlashAttribute("message", "Personnel enregistre avec success.");

		return "redirect:/personnel";
	}

	@GetMapping("/MIpersonnel")
	public String MInitial(@RequestParam int id, Model model) {

		Personnel p = personnelrepo.findById(id).get();

		int page = 0;
		int size = 5;

	
		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("tabPersonnel",ListePersonnel(page,size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("tabPersonnel",ListePersonnel(page,size).size());
		model.addAttribute("Personnel", p);

		return "Personnel";
	}

	@PostMapping("/MFpersonnel")
	public String MFinal(RedirectAttributes ra, @ModelAttribute Personnel personnel) {

		if (personnel.getNom().equals("") || personnel.getNU().equals("") || personnel.getMDP().equals("")
				|| personnel.getGroupe().getId() == 0 || personnel.getNom().equals(" ") || personnel.getNU().equals(" ")
				|| personnel.getMDP().equals(" ") || personnel.getGroupe().getId() == 0) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");

			return "redirect:/personnel";
		}

		personnelrepo.save(personnel);

		ra.addFlashAttribute("message", "Personnel modifie avec success.");

		return "redirect:/personnel";
	}

	@GetMapping("/Spersonnel")
	public String SupprimerPersonnel(@RequestParam int id, RedirectAttributes ra) {

		Optional<Personnel> opc = personnelrepo.findById(id);

		if (opc.isPresent()) {

			personnelrepo.deleteById(id);

			ra.addFlashAttribute("message", "Personnel supprime avec success.");
			return "redirect:/personnel";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelqu'un qui n'existe pas!!");

		return "redirect:/personnel";
	}

}
