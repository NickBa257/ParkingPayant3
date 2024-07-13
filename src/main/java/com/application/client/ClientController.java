package com.application.client;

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
public class ClientController {

	@Autowired
	ClientRepo clientrepo;

	public ArrayList<Client> ListeClient() {
		return (ArrayList<Client>) clientrepo.findAll();
	}

	@GetMapping("/client")
	public String pageclient(HttpServletRequest request, Model model) {

		model.addAttribute("Client", new Client());
		model.addAttribute("tabClient", ListeClient());
		model.addAttribute("Path", request.getRequestURI());

		return "Client";
	}

	@PostMapping("/Aclient")
	public String Ajoutclient(@ModelAttribute Client client, Model model) {

		if (client.getNom().matches("null")) {
			model.addAttribute("msg", "L'operation que vous demandez ne peut s'executer!");

			System.out.println(1);

		} else {
			clientrepo.save(client);
		}

		return "redirect:/client";
	}

	@GetMapping("/MIclient")
	public String MInitial(@RequestParam long id, Model model) {

		Client c = clientrepo.findById(id).get();

		model.addAttribute("Client", c);
		model.addAttribute("tabClient", ListeClient());

		return "Client";
	}

	@PostMapping("/MFclient")
	public String MFinal(Model model, @ModelAttribute Client client) {

		if (client.getNom().matches("null")) {
			model.addAttribute("msg", "L'operation que vous demandez ne peut s'executer!");

			System.out.println(1);
		} else {
			clientrepo.save(client);
		}

		return "redirect:/client";
	}

	@GetMapping("/Sclient")
	public String Supprimerclient(@RequestParam long id, Model model) {
		
		clientrepo.deleteById(id);

		return "redirect:/client";
	}

}
