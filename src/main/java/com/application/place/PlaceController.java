package com.application.place;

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

import com.application.bloc.Bloc;
import com.application.bloc.BlocRepo;

@Controller
public class PlaceController {

	@Autowired
	PlaceRepo placerepo;

	@Autowired
	BlocRepo blocrepo;

	public List<Bloc> ListeBloc() {
		return blocrepo.findAll();
	}

	public List<Place> ListePlace(int pge, int size) {

		Pageable pageable = PageRequest.of(pge, size);

		return placerepo.findAll(pageable).getContent();
	}

	@GetMapping("/place")
	public String pagePlace(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("tabPlace", ListePlace(page, size));
		model.addAttribute("Place", new Place());

		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListePlace(page, size).size());

		return "Place";
	}

	@PostMapping("/Aplace")
	public String AjoutPlace(@ModelAttribute Place place, RedirectAttributes ra) {

		if (place.getNumero().equals("") || place.getBloc().getId() == 0 || place.getNumero().equals(" ")
				|| place.getBloc().getId() == 0) {

			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/place";
		}

		placerepo.save(place);

		ra.addFlashAttribute("message", "Place enregistre avec success.");

		return "redirect:/place";
	}

	@GetMapping("/MIplace")
	public String MInitial(@RequestParam int id, Model model) {

		Place p = placerepo.findById(id).get();

		int page = 0;
		int size = 5;

		model.addAttribute("tabPlace", ListePlace(page, size));
		model.addAttribute("Place", p);

		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListePlace(page, size).size());

		return "Place";
	}

	@PostMapping("/MFplace")
	public String MFinal(@ModelAttribute Place place, RedirectAttributes ra) {

		if (place.getNumero().equals("") || place.getBloc().getId() == 0 || place.getNumero().equals(" ")
				|| place.getBloc().getId() == 0) {

			ra.addFlashAttribute("message", "Vous devez completez les champs");
			return "redirect:/place";
		}

		placerepo.save(place);

		ra.addFlashAttribute("message", "Place modifie avec success.");

		return "redirect:/place";
	}

	@GetMapping("/Splace")
	public String SupprimerPlace(@RequestParam int id, RedirectAttributes ra) {

		Optional<Place> opc = placerepo.findById(id);

		if (opc.isPresent()) {
			placerepo.deleteById(id);
			ra.addFlashAttribute("message", "Place supprime avec success.");
			return "redirect:/place";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelque chose qui n'existe pas!!");

		return "redirect:/place";
	}

}
