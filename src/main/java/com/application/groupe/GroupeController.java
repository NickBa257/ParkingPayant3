package com.application.groupe;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class GroupeController {

	@Autowired
	GroupeRepo grouperepo;

	public ArrayList<Groupe> ListeGroupe() {
		return (ArrayList<Groupe>) grouperepo.findAll();
	}

	@GetMapping("/groupe")
	public String pageGroupe(HttpServletRequest request,Model model) {

		model.addAttribute("Groupe", new Groupe());
		model.addAttribute("tabGroupe", ListeGroupe());
		
		model.addAttribute("Path",request.getRequestURI());
		
	
		return "Groupe";
	}

	@PostMapping("/Agroupe")
	public String AjoutGroupe(@ModelAttribute Groupe groupe, Model model) {

		model.addAttribute("tabGroupe", ListeGroupe());
		grouperepo.save(groupe);

		return "redirect:/groupe";
	}
	
	@GetMapping("/MIgroupe")
	public String MInitial(@RequestParam int id,Model model) {
		
       Groupe g = grouperepo.findById(id).get();
       
       model.addAttribute("Groupe", g);
       model.addAttribute("tabGroupe", ListeGroupe());
        
		return "Groupe";
	}
	
	
	@PostMapping("/MFgroupe")
	public String MFinal(Model model,@ModelAttribute Groupe groupe) {
		
		model.addAttribute("Groupe", new Groupe());
		model.addAttribute("tabGroupe", ListeGroupe());
		
		grouperepo.save(groupe);
	
		return "redirect:/groupe";
	}
	
	@GetMapping("/Sgroupe")
	public String SupprimerGroupe(@RequestParam int id,Model model) {
		
		model.addAttribute("Groupe", new Groupe());
		model.addAttribute("tabGroupe", ListeGroupe());
		
		grouperepo.deleteById(id);
		
		return "redirect:/groupe";
	}
	
	

}
