package com.application.place;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.bloc.Bloc;
import com.application.bloc.BlocRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PlaceController {

	@Autowired
	PlaceRepo placerepo;

	@Autowired
	BlocRepo blocrepo;

	
	public ArrayList<Bloc> ListeBloc() {
		return  (ArrayList<Bloc>) blocrepo.findAll();
	}

	public ArrayList<Place> ListePlace() {	
		return  (ArrayList<Place>) placerepo.findAll();		
	}
	

	@GetMapping("/place")
	public String pagePlace(HttpServletRequest request,Model model) {

		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("tabPlace", ListePlace());
		model.addAttribute("Place", new Place());

		model.addAttribute("Path",request.getRequestURI());
		
		return "Place";
	}

	@PostMapping("/Aplace")
	public String AjoutPlace(@ModelAttribute Place Place, Model model) {

		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("tabPlace", ListePlace());
		placerepo.save(Place);

		return "redirect:/place";
	}
	
	
	@GetMapping("/MIplace")
	public String MInitial(@RequestParam int id,Model model) {
			    
	    Place p = placerepo.findById(id).get();	    

		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("tabPlace", ListePlace());
		model.addAttribute("Place", p);
			    
	    return "Place";
	}

	
	
	@PostMapping("/MFplace")
	public String MFinal(Model model,@ModelAttribute Place Place) {
		
		model.addAttribute("tabPlace", ListePlace());
		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("Place", new Place());
		
		placerepo.save(Place);
	
		return "redirect:/place";
	}
	
	@GetMapping("/Splace")
	public String SupprimerPlace(@RequestParam int id,Model model) {
		
		model.addAttribute("tabPlace", ListePlace());
		model.addAttribute("tabBloc", ListeBloc());
		model.addAttribute("Place", new Place());
		
		placerepo.deleteById(id);
		
		return "redirect:/place";
	}

	
}
