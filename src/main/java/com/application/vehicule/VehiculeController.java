package com.application.vehicule;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.type.Type;
import com.application.type.TypeRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class VehiculeController {


	@Autowired
	VehiculeRepo vehiculerepo;

	@Autowired
	TypeRepo typerepo;

	
	public ArrayList<Type> ListeType() {
		return  (ArrayList<Type>) typerepo.findAll();
	}

	public ArrayList<Vehicule> ListeVehicule() {	
		return  (ArrayList<Vehicule>) vehiculerepo.findAll();		
	}
	

	@GetMapping("/vehicule")
	public String pageVehicule(HttpServletRequest request,Model model) {

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("Vehicule", new Vehicule());
		
		model.addAttribute("Path",request.getRequestURI());
		

		return "Vehicule";
	}

	@PostMapping("/Avehicule")
	public String AjoutVehicule(@ModelAttribute Vehicule Vehicule, Model model) {

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabVehicule", ListeVehicule());
		vehiculerepo.save(Vehicule);

		return "redirect:/vehicule";
	}
	
	
	@GetMapping("/MIvehicule")
	public String MInitial(@RequestParam String id,Model model) {
			    
	    Vehicule v = vehiculerepo.findById(id).get();	    

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("Vehicule", v);
			    
	    return "Vehicule";
	}

	
	
	@PostMapping("/MFvehicule")
	public String MFinal(Model model,@ModelAttribute Vehicule Vehicule) {
		
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("tabType", ListeType());
		model.addAttribute("Vehicule", new Vehicule());
		
		vehiculerepo.save(Vehicule);
	
		return "redirect:/vehicule";
	}
	
	@GetMapping("/Svehicule")
	public String SupprimerVehicule(@RequestParam String id,Model model) {
		
		model.addAttribute("tabVehicule", ListeVehicule());
		model.addAttribute("tabType", ListeType());
		model.addAttribute("Vehicule", new Vehicule());
		
		vehiculerepo.deleteById(id);
		
		return "redirect:/vehicule";
	}
	
}
