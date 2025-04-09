package com.application;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.personnel.Personnel;

import jakarta.servlet.http.HttpSession;

@Controller
public class Accueil {

	@Autowired
	private Authentification auth;

	@Autowired
	private HttpSession session;

	@Autowired
	private Statistique stat;

	@GetMapping({ "/home", "/" })
	public String maison(Model model) {
		return "PageConnection";
	}

	@GetMapping("/SessionT")
	public String SessionTermine(
			@RequestParam(required = false, defaultValue = "La session a termine.Reconnectez-vous!") String message,
			Model model) {

		model.addAttribute("message", message);

		return "PageConnection";
	}

	@PostMapping("/Connect")
	public String connect(@RequestParam("NU") String nu, @RequestParam("MDP") String mdp, Model model) {

		Personnel p = auth.connect(nu, mdp);

		if (p != null) {
			session.setAttribute("Personnel", p);

			Double revenu = stat.RevenuJournalier(LocalDate.now().toString());

			if (revenu == null) {
				revenu = 0d;
			}

			model.addAttribute("RevenuJournalier", revenu);
			model.addAttribute("NbreAbonne", stat.NbreAbonne());
			model.addAttribute("NbreReservation", stat.NbreReservation(LocalDate.now().toString()));
			model.addAttribute("nbrePlaceDispo", stat.nbrePlaceDispo());

			return "Home";
		}

		model.addAttribute("message", "Nom d'utilisateur ou Mot de Passe incorrect!");

		return "PageConnection";
	}

	@GetMapping("/dashBoard")
	public String dashBoard(Model model) {

		Double revenu = stat.RevenuJournalier(LocalDate.now().toString());

		if (revenu == null) {
			revenu = 0d;
		}

		model.addAttribute("RevenuJournalier", revenu);
		model.addAttribute("NbreAbonne", stat.NbreAbonne());
		model.addAttribute("NbreReservation", stat.NbreReservation(LocalDate.now().toString()));
		model.addAttribute("nbrePlaceDispo", stat.nbrePlaceDispo());

		return "Home";
	}

	@GetMapping("/Deconnection")
	public String Deconnect() {

		if (session.getAttribute("Personnel") instanceof Personnel) {
			session.invalidate();
		}
		return "redirect:/home";
	}

}
