package com.application.type;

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

@Controller
public class TypeController {

	@Autowired
	TypeRepo typerepo;

	public List<Type> ListeType(int pge, int size) {

		Pageable pageable = PageRequest.of(pge, size);

		return typerepo.findAll(pageable).getContent();
	}

	@GetMapping("/type")
	public String pageType(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("Type", new Type());
		model.addAttribute("tabType", ListeType(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeType(page, size).size());

		return "Type";
	}

	@PostMapping("/Atype")
	public String AjoutType(@ModelAttribute Type type, RedirectAttributes ra) {

		if (type.getDesignation().equals("") || type.getTarif_minute() == 0 || type.getTarif_Abonne() == 0
				|| type.getDesignation().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/type";
		}

		typerepo.save(type);
		ra.addFlashAttribute("message", "Type de Vehicule enregistre avec success.");

		return "redirect:/type";
	}

	@GetMapping("/MItype")
	public String MInitial(@RequestParam int id, Model model) {

		Type t = typerepo.findById(id).get();

		int page = 0;
		int size = 5;
		
		model.addAttribute("Type", t);
		model.addAttribute("tabType", ListeType(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeType(page, size).size());

		return "Type";
	}

	@PostMapping("/MFtype")
	public String MFinal(@ModelAttribute Type type, RedirectAttributes ra) {

		if (type.getDesignation().equals("") || type.getTarif_minute() == 0 || type.getTarif_Abonne() == 0
				|| type.getDesignation().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/type";
		}

		typerepo.save(type);
		ra.addFlashAttribute("message", "Type de Vehicule modifie avec success.");

		return "redirect:/type";
	}

	@GetMapping("/Stype")
	public String SupprimerType(@RequestParam int id, RedirectAttributes ra) {

		Optional<Type> opc = typerepo.findById(id);

		if (opc.isPresent()) {
			typerepo.deleteById(id);
			ra.addFlashAttribute("message", "Type de vehicule supprime avec success.");
			return "redirect:/type";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelque chose qui n'existe pas!!");

		return "redirect:/type";
	}

}
