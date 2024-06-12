package com.application.bloc;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.place.Place;
import com.application.place.PlaceRepo;
import com.application.type.Type;
import com.application.type.TypeRepo;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class BlocController {
	
	@Autowired
	BlocRepo blocrepo;

	@Autowired
	TypeRepo typerepo;
	
	
	//A part
	@Autowired
	PlaceRepo placerepo;

	
	public ArrayList<Type> ListeType() {
		return  (ArrayList<Type>) typerepo.findAll();
	}
	
	public ArrayList<Bloc> ListeBloc() {
		return  (ArrayList<Bloc>) blocrepo.findAll();
	}
	

	public ArrayList<Bloc> ListeBlocAvecPlace() {
		
		ArrayList<Bloc>tabBloc = (ArrayList<Bloc>) blocrepo.findAll();
		
		int NbrePlace[]=NbrePlaceMethode();
		
		for(int i=0; i<tabBloc.size() ; i++) {
		     tabBloc.get(i).setNbrePlace(NbrePlace[i]);	
		}
		
		return tabBloc ;		
	}
	
	
	public int[]  NbrePlaceMethode() {
		
		ArrayList<Place> tabPlace = (ArrayList<Place>) placerepo.findAll();
		
		 int NbrePlace[] = new int[100];
		
		int compteur=0;
		
		
		for(int i=0; i<ListeBloc().size(); i++) {
			
			for(int j=0; j<tabPlace.size(); j++) {
				
				if(  ListeBloc().get(i).equals(tabPlace.get(j).getBloc())  ) {
					compteur = compteur+1;
				}
			}
			
			NbrePlace[i]= compteur;	
			compteur=0;
		}
	
		
		return NbrePlace;
	}
	
	
	

	@GetMapping("/bloc")
	public String pageBloc(HttpServletRequest request,Model model) {

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabBloc", ListeBlocAvecPlace());
		model.addAttribute("Bloc", new Bloc());
		
		model.addAttribute("Path",request.getRequestURI());
		

		return "Bloc";
	}

	@PostMapping("/Abloc")
	public String AjoutBloc(@ModelAttribute Bloc Bloc, Model model) {

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabBloc", ListeBlocAvecPlace());
		blocrepo.save(Bloc);

		return "redirect:/bloc";
	}
	
	
	@GetMapping("/MIbloc")
	public String MInitial(@RequestParam int id,Model model) {
			    
	    Bloc b = blocrepo.findById(id).get();	    

		model.addAttribute("tabType", ListeType());
		model.addAttribute("tabBloc", ListeBlocAvecPlace());
		model.addAttribute("Bloc", b);
			    
	    return "Bloc";
	}

	
	
	@PostMapping("/MFbloc")
	public String MFinal(Model model,@ModelAttribute Bloc Bloc) {
		
		model.addAttribute("tabBloc", ListeBlocAvecPlace());
		model.addAttribute("tabType", ListeType());
		model.addAttribute("Bloc", new Bloc());
		
		blocrepo.save(Bloc);
	
		return "redirect:/bloc";
	}
	
	@GetMapping("/Sbloc")
	public String SupprimerBloc(@RequestParam int id,Model model) {
		
		model.addAttribute("tabBloc", ListeBlocAvecPlace());
		model.addAttribute("tabType", ListeType());
		model.addAttribute("Bloc", new Bloc());
		
		blocrepo.deleteById(id);
		
		return "redirect:/bloc";
	}


}
