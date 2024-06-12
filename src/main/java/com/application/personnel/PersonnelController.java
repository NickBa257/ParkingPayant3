package com.application.personnel;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.groupe.Groupe;
import com.application.groupe.GroupeRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PersonnelController {

	@Autowired
	PersonnelRepo personnelrepo;

	@Autowired
	GroupeRepo grouperepo;

	
	public ArrayList<Groupe> ListeGroupe() {
		return  (ArrayList<Groupe>) grouperepo.findAll();
	}

	public ArrayList<Personnel> ListePersonnel() {	
		return  (ArrayList<Personnel>) personnelrepo.findAll();		
	}
	

	@GetMapping("/personnel")
	public String pagePersonnel(HttpServletRequest request,Model model) {

		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("tabPersonnel", ListePersonnel());
		model.addAttribute("Personnel", new Personnel());
		
		model.addAttribute("Path",request.getRequestURI());
		

		return "Personnel";
	}

	@PostMapping("/Apersonnel")
	public String AjoutPersonnel(@ModelAttribute Personnel personnel, Model model) {

		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("tabPersonnel", ListePersonnel());
		personnelrepo.save(personnel);

		return "redirect:/personnel";
	}
	
	
	@GetMapping("/MIpersonnel")
	public String MInitial(@RequestParam int id,Model model) {
			    
	    Personnel p = personnelrepo.findById(id).get();	    

		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("tabPersonnel", ListePersonnel());
		model.addAttribute("Personnel", p);
			    
	    return "Personnel";
	}

	
	
	@PostMapping("/MFpersonnel")
	public String MFinal(Model model,@ModelAttribute Personnel personnel) {
		
		model.addAttribute("tabPersonnel", ListePersonnel());
		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("Personnel", new Personnel());
		
		personnelrepo.save(personnel);
	
		return "redirect:/personnel";
	}
	
	@GetMapping("/Spersonnel")
	public String SupprimerPersonnel(@RequestParam int id,Model model) {
		
		model.addAttribute("tabPersonnel", ListePersonnel());
		model.addAttribute("tabGroupe", ListeGroupe());
		model.addAttribute("Personnel", new Personnel());
		
		personnelrepo.deleteById(id);
		
		return "redirect:/personnel";
	}

}
