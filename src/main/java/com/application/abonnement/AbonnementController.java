package com.application.abonnement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.client.Client;
import com.application.client.ClientRepo;
import com.application.personnel.Personnel;
import com.application.place.Place;
import com.application.place.PlaceRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

import jakarta.servlet.http.HttpSession;

@Controller
public class AbonnementController {

	@Autowired
	private AbonnementRepo abonnementrepo;

	@Autowired
	private ClientRepo clientrepo;

	@Autowired
	private VehiculeRepo vehiculerepo;

	@Autowired
	private PlaceRepo placeRepo;

	@Autowired
	private HttpSession session;

	public List<Abonnement> ListeAbonnement(int pageA, int sizeA) {

		Pageable pageable = PageRequest.of(pageA, sizeA, Sort.by(Direction.DESC, "id"));
		return abonnementrepo.findAll(pageable).getContent();
	}

	public List<Client> ListeClient(int pageC, int sizeC) {
		Pageable pageable = PageRequest.of(pageC, sizeC, Sort.by(Direction.DESC, "id"));
		return clientrepo.findAll(pageable).getContent();
	}

	public List<Vehicule> ListeVehicule(int pageV, int sizeV) {
		Pageable pageable = PageRequest.of(pageV, sizeV, Sort.by(Direction.DESC, "id"));
		return vehiculerepo.findAll(pageable).getContent();
	}

	public List<Place> ListePlace() {
		return placeRepo.placesDisponibles();
	}

	@GetMapping("/abonnement")
	public String pageAbonnement(@RequestParam(defaultValue = "5") int sizeA,
			@RequestParam(defaultValue = "0") int pageA, @RequestParam(defaultValue = "5") int sizeV,
			@RequestParam(defaultValue = "0") int pageV, @RequestParam(defaultValue = "5") int sizeC,
			@RequestParam(defaultValue = "0") int pageC, Model model) {

		model.addAttribute("tabAbonnement", ListeAbonnement(pageA, sizeA));
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("sizeA", sizeA);
		model.addAttribute("currentPageA", pageA);
		model.addAttribute("totalPagesA", ListeAbonnement(pageA, sizeA).size());

		model.addAttribute("tabClient", ListeClient(pageC, sizeA));
		model.addAttribute("sizeC", sizeC);
		model.addAttribute("currentPageC", pageC);
		model.addAttribute("totalPagesC", ListeClient(pageC, sizeC).size());

		model.addAttribute("tabVehicule", ListeVehicule(pageV, sizeV));
		model.addAttribute("sizeV", sizeV);
		model.addAttribute("currentPageV", pageA);
		model.addAttribute("totalPagesV", ListeVehicule(pageA, sizeA).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Abonnement";
	}

	@GetMapping("/RechercheAC")
	public String RechercheAC(@RequestParam(defaultValue = "5") int sizeA, @RequestParam(defaultValue = "0") int pageA,
			@RequestParam(defaultValue = "5") int sizeV, @RequestParam(defaultValue = "0") int pageV,
			@RequestParam(defaultValue = "5") int sizeC, @RequestParam(defaultValue = "0") int pageC,
			@RequestParam(name = "clientRe", required = false) String clientRe, Model model) {

		model.addAttribute("tabAbonnement", ListeAbonnement(pageA, sizeA));
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("sizeA", sizeA);
		model.addAttribute("currentPageA", pageA);
		model.addAttribute("totalPagesA", ListeAbonnement(pageA, sizeA).size());

		model.addAttribute("tabClient", clientrepo.Recherche(clientRe));
		model.addAttribute("sizeC", sizeC);
		model.addAttribute("currentPageC", pageC);
		model.addAttribute("totalPagesC", ListeClient(pageC, sizeC).size());

		model.addAttribute("tabVehicule", ListeVehicule(pageV, sizeV));
		model.addAttribute("sizeV", sizeV);
		model.addAttribute("currentPageV", pageA);
		model.addAttribute("totalPagesV", ListeVehicule(pageA, sizeA).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Abonnement";
	}

	@GetMapping("/RechercheAV")
	public String RechercheAV(@RequestParam(defaultValue = "5") int sizeA, @RequestParam(defaultValue = "0") int pageA,
			@RequestParam(defaultValue = "5") int sizeV, @RequestParam(defaultValue = "0") int pageV,
			@RequestParam(defaultValue = "5") int sizeC, @RequestParam(defaultValue = "0") int pageC,
			@RequestParam(name = "vehiculeRe", required = false) String vehiculeRe, Model model) {

		model.addAttribute("tabAbonnement", ListeAbonnement(pageA, sizeA));
		model.addAttribute("Abonnement", new Abonnement());
		model.addAttribute("sizeA", sizeA);
		model.addAttribute("currentPageA", pageA);
		model.addAttribute("totalPagesA", ListeAbonnement(pageA, sizeA).size());

		model.addAttribute("tabClient", ListeClient(pageC, sizeC));
		model.addAttribute("sizeC", sizeC);
		model.addAttribute("currentPageC", pageC);
		model.addAttribute("totalPagesC", ListeClient(pageC, sizeC).size());

		model.addAttribute("tabVehicule", vehiculerepo.Recherche(vehiculeRe));
		model.addAttribute("sizeV", sizeV);
		model.addAttribute("currentPageV", pageA);
		model.addAttribute("totalPagesV", ListeVehicule(pageA, sizeA).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Abonnement";
	}

	@PostMapping("/Aabonnement")
	public String AjoutAbonnement(@RequestParam("client") String clientNom,
			@RequestParam("vehicule") String vehiculeNom, @RequestParam("place") String place,
			@RequestParam("periode") int periode) {

		Client c = clientrepo.ChercherParNom(clientNom);
		Vehicule v = vehiculerepo.ChercherParImmatriculation(vehiculeNom);
		Place p = placeRepo.recherchePlaceParDesignation(place);

		Personnel persoEnCours = null;

		if (session.getAttribute("Personnel") instanceof Personnel) {
			persoEnCours = (Personnel) session.getAttribute("Personnel");
		}

		if (c == null || v == null || p == null) {
			return "redirect:/abonnement";
		}

		Abonnement ab = new Abonnement(v, c, periode, p);

		double aPaye = ab.getVehicule().getType().getTarif_Abonne() * ab.getPeriode();

		ab.setFrais(aPaye);
		ab.setPersonnel(persoEnCours);

		abonnementrepo.save(ab);

		return "redirect:/abonnement";
	}

	@GetMapping("/MIabonnement")
	public String MInitial(@RequestParam long id, Model model) {

		Abonnement a = abonnementrepo.findById(id).get();

		int page = 0;
		int size = 5;

		model.addAttribute("tabAbonnement", ListeAbonnement(page, size));
		model.addAttribute("Abonnement", a);
		model.addAttribute("sizeA", size);
		model.addAttribute("currentPageA", page);
		model.addAttribute("totalPagesA", ListeAbonnement(page, size).size());

		model.addAttribute("tabClient", ListeClient(page, size));
		model.addAttribute("sizeC", size);
		model.addAttribute("currentPageC", page);
		model.addAttribute("totalPagesC", ListeClient(page, size).size());

		model.addAttribute("tabVehicule", ListeVehicule(page, size));
		model.addAttribute("sizeV", size);
		model.addAttribute("currentPageV", page);
		model.addAttribute("totalPagesV", ListeVehicule(page, size).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Abonnement";
	}

	@PostMapping("/MFabonnement")
	public String MFinal(Model model, @ModelAttribute Abonnement Abonnement) {

		abonnementrepo.save(Abonnement);

		return "redirect:/abonnement";
	}

	@GetMapping("/Sabonnement")
	public String SupprimerAbonnement(@RequestParam long id, Model model) {

		abonnementrepo.deleteById(id);

		return "redirect:/abonnement";
	}

	@GetMapping("/printAbonnement")
	public String Impression(@RequestParam long id, Model model) {

		Abonnement a = abonnementrepo.findById(id).get();
		model.addAttribute("a", a);

		return "FactureA";
	}

}
