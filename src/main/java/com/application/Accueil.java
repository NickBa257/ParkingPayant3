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
	Authentification auth;

	@Autowired
	HttpSession session;

	@Autowired
	Statistique stat;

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

			/*model.addAttribute("RevenuJournalier", stat.RevenuJournalier(LocalDate.now().toString()));
			model.addAttribute("NbreAbonne", stat.NbreAbonne());
			model.addAttribute("NbreReservation", stat.NbreReservation(LocalDate.now().toString()));*/
			
			model.addAttribute("RevenuJournalier", 10000);
			model.addAttribute("NbreAbonne", 3);
			model.addAttribute("NbreReservation", 5);

			return "Home";
		}

		model.addAttribute("message", "Nom d'utilisateur ou Mot de Passe incorrect!");

		return "PageConnection";
	}

	@GetMapping("/Deconnection")
	public String Deconnect() {

		if (session.getAttribute("Personnel") instanceof Personnel) {
			session.invalidate();
		}
		return "redirect:/home";
	}

}
