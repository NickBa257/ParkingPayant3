package com.application.type;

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
public class TypeController {

	@Autowired
	TypeRepo typerepo;

	public ArrayList<Type> ListeType() {
		return (ArrayList<Type>) typerepo.findAll();
	}

	@GetMapping("/type")
	public String pageType(HttpServletRequest request,Model model) {

		model.addAttribute("Type", new Type());
		model.addAttribute("tabType", ListeType());
		
		model.addAttribute("Path",request.getRequestURI());
		

		return "Type";
	}

	@PostMapping("/Atype")
	public String AjoutType(@ModelAttribute Type Type, Model model) {

		model.addAttribute("tabType", ListeType());
		typerepo.save(Type);

		return "redirect:/type";
	}

	@GetMapping("/MItype")
	public String MInitial(@RequestParam int id, Model model) {

		Type t = typerepo.findById(id).get();

		model.addAttribute("Type", t);
		model.addAttribute("tabType", ListeType());

		return "Type";
	}

	@PostMapping("/MFtype")
	public String MFinal(Model model, @ModelAttribute Type Type) {

		model.addAttribute("Type", new Type());
		model.addAttribute("tabType", ListeType());

		typerepo.save(Type);

		return "redirect:/type";
	}

	@GetMapping("/Stype")
	public String SupprimerType(@RequestParam int id, Model model) {

		model.addAttribute("Type", new Type());
		model.addAttribute("tabType", ListeType());

		typerepo.deleteById(id);

		return "redirect:/type";
	}

}
