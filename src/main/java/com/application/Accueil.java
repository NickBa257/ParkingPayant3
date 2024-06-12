package com.application;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Accueil {

	@GetMapping({ "/Parking", "/home" })
	public String maison(HttpServletRequest request,Model model) {
		
		model.addAttribute("Path",request.getRequestURI());
		
		return "Home";
	}

}
