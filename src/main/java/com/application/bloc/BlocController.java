package com.application.bloc;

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
public class BlocController {

	@Autowired
	private BlocRepo blocrepo;

	public List<Bloc> ListeBloc(int pge, int size) {

		Pageable pageable = PageRequest.of(pge, size);

		return blocrepo.findAll(pageable).getContent();
	}

	@GetMapping("/bloc")
	public String pageBloc(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("Bloc", new Bloc());

		model.addAttribute("tabBloc", ListeBloc(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeBloc(page, size).size());

		return "Bloc";
	}

	@PostMapping("/Abloc")
	public String AjoutBloc(@ModelAttribute Bloc bloc, RedirectAttributes ra) {

		if (bloc.getNumero().isBlank()) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/bloc";
		}

		blocrepo.save(bloc);
		ra.addFlashAttribute("message", "Bloc enregistre avec success.");

		return "redirect:/bloc";
	}

	@GetMapping("/MIbloc")
	public String MInitial(@RequestParam int id, Model model) {

		Bloc b = blocrepo.findById(id).get();

		int page = 0;
		int size = 5;

		model.addAttribute("Bloc", b);
		model.addAttribute("tabBloc", ListeBloc(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeBloc(page, size).size());

		return "Bloc";
	}

	@PostMapping("/MFbloc")
	public String MFinal(Model model, RedirectAttributes ra, @ModelAttribute Bloc bloc) {

		if (bloc.getNumero().isBlank()) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/bloc";
		}

		blocrepo.save(bloc);
		ra.addFlashAttribute("message", "Bloc modifie avec success.");

		return "redirect:/bloc";
	}

	@GetMapping("/Sbloc")
	public String SupprimerBloc(@RequestParam int id, RedirectAttributes ra) {

		Optional<Bloc> opc = blocrepo.findById(id);

		if (opc.isPresent()) {
			blocrepo.deleteById(id);
			ra.addFlashAttribute("message", "Bloc supprime avec success.");
			return "redirect:/bloc";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelque chose  qui n'existe pas!!");

		return "redirect:/bloc";
	}

}
