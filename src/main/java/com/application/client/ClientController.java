package com.application.client;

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
public class ClientController {

	@Autowired
	ClientRepo clientrepo;

	public List<Client> ListeClient(int pge, int size) {

		Pageable pageable = PageRequest.of(pge, size);

		return  clientrepo.findAll(pageable).getContent();
	}

	@GetMapping("/client")
	public String pageclient(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
			Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("Client", new Client());

		model.addAttribute("tabClient", ListeClient(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeClient(page, size).size());

		return "Client";
	}

	@PostMapping("/Aclient")
	public String Ajoutclient(@ModelAttribute Client client, RedirectAttributes ra) {

		if (client.getNom().equals("") || client.getAdresse().equals("") || client.getNom().equals(" ")
				|| client.getAdresse().equals(" ")) {
			ra.addFlashAttribute("message", "Vous devez completez tous les champs!");
			return "redirect:/client";
		}

		clientrepo.save(client);
		ra.addFlashAttribute("message", "Client enregistre avec success.");

		return "redirect:/client";
	}

	@GetMapping("/MIclient")
	public String MInitial(@RequestParam long id, Model model) {

		Client c = clientrepo.findById(id).get();

		int page = 0;
		int size = 5;


		model.addAttribute("Client", c);

		model.addAttribute("tabClient", ListeClient(page, size));
		model.addAttribute("size", size);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", ListeClient(page, size).size());
		
		return "Client";
	}

	@PostMapping("/MFclient")
	public String MFinal(RedirectAttributes ra, @ModelAttribute Client client) {

		if (client.getNom().equals("") || client.getAdresse().equals("") || client.getNom().equals(" ")
				|| client.getAdresse().equals(" ")) {
			ra.addFlashAttribute("message", "L'operation que vous voulez faire est impossible!");
			return "redirect:/client";
		}

		clientrepo.save(client);
		ra.addFlashAttribute("message", "Client modifie avec success.");

		return "redirect:/client";
	}

	@GetMapping("/Sclient")
	public String Supprimerclient(RedirectAttributes ra, @RequestParam long id) {

		Optional<Client> opc = clientrepo.findById(id);

		if (opc.isPresent()) {
			clientrepo.deleteById(id);
			ra.addFlashAttribute("message", "Client supprime avec success.");
			return "redirect:/client";
		}

		ra.addFlashAttribute("message",
				"L'operation est impossible.\nVous essayer de supprimer quelqu'un qui n'existe pas!!");

		return "redirect:/client";
	}

	@GetMapping("/RechercheC")
	public String Recherche(@RequestParam("nom") String nom) {

		return "abonnement";
	}

}
