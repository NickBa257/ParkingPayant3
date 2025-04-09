package com.application.reservation;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.application.personnel.Personnel;
import com.application.place.Place;
import com.application.place.PlaceRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

import jakarta.servlet.http.HttpSession;

@Controller
public class ReservationController {

	@Autowired
	private ReservationRepo reservationrepo;

	@Autowired
	private VehiculeRepo vehiculerepo;

	@Autowired
	private PlaceRepo placeRepo;

	@Autowired
	private HttpSession session;

	public List<Reservation> ListeReservation(int pageR, int sizeR) {
		Pageable pageable = PageRequest.of(pageR, sizeR, Sort.by(Direction.DESC, "id"));
		return reservationrepo.findAll(pageable).getContent();
	}

	public List<Vehicule> ListeVehicule(int pageV, int sizeV) {
		Pageable pageable = PageRequest.of(pageV, sizeV, Sort.by(Direction.DESC, "id"));
		return vehiculerepo.findAll(pageable).getContent();
	}

	public List<Place> ListePlace() {
		return placeRepo.placesDisponibles();
	}

	@GetMapping("/reservation")
	public String pageReservation(@RequestParam(defaultValue = "0") int pageR,
			@RequestParam(defaultValue = "5") int sizeR, @RequestParam(defaultValue = "0") int pageV,
			@RequestParam(defaultValue = "5") int sizeV, Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("sizeR", sizeR);
		model.addAttribute("currentPageR", pageR);
		model.addAttribute("totalPagesR", ListeReservation(pageR, sizeR).size());
		model.addAttribute("tabReservation", ListeReservation(pageR, sizeR));

		model.addAttribute("tabVehicule", ListeVehicule(pageV, sizeV));
		model.addAttribute("sizeV", sizeV);
		model.addAttribute("currentPageV", pageV);
		model.addAttribute("totalPagesV", ListeVehicule(pageV, sizeV).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Reservation";
	}

	@GetMapping("/RechercheRV")
	public String RechercheRV(@RequestParam(defaultValue = "0") int pageR, @RequestParam(defaultValue = "5") int sizeR,
			@RequestParam(defaultValue = "0") int pageV, @RequestParam(defaultValue = "5") int sizeV,
			@RequestParam(name = "vehiculeRe", required = true) String vehiculeRe, Model model) {

		if (model.getAttribute("message") != null) {
			model.addAttribute("message", model.getAttribute("message"));
		}

		model.addAttribute("sizeR", sizeR);
		model.addAttribute("currentPageR", pageR);
		model.addAttribute("totalPagesR", ListeReservation(pageR, sizeR).size());
		model.addAttribute("tabReservation", ListeReservation(pageR, sizeR));

		model.addAttribute("tabVehicule", vehiculerepo.Recherche(vehiculeRe));
		model.addAttribute("sizeV", sizeV);
		model.addAttribute("currentPageV", pageV);
		model.addAttribute("totalPagesV", ListeVehicule(pageV, sizeV).size());

		model.addAttribute("tabPlace", ListePlace());

		return "Reservation";
	}

	@PostMapping("/Areservation")
	public String AjoutReservation(@RequestParam("vehicule") String nV, @RequestParam("place") String place,
			RedirectAttributes ra) {

		Reservation r = null;

		Vehicule v = vehiculerepo.ChercherParImmatriculation(nV);

		Place p = placeRepo.recherchePlaceParDesignation(place);

		if (v == null) {

			ra.addFlashAttribute("message", "Ce vehicule n'existe pas dans la base de donnee.Enregistre le d'abord");

			return "redirect:/reservation";
		}

		if (p == null) {

			ra.addFlashAttribute("message", "Entrer une place valide!");

			return "redirect:/reservation";
		}

		r = new Reservation(v, p);

		reservationrepo.save(r);

		ra.addFlashAttribute("message", "Vehicule enregistre avec success.");

		return "redirect:/reservation";
	}

	@GetMapping("/Payreservation")
	public String Payement(@RequestParam long id, RedirectAttributes ra) {

		Reservation r = reservationrepo.findById(id).get();

		Personnel persoEnCours = null;

		if (session.getAttribute("Personnel") instanceof Personnel) {
			persoEnCours = (Personnel) session.getAttribute("Personnel");
		}

		if (r.getFrais() == 0) {

			r.setDate_Sortie(LocalDateTime.now());

			long TempsEcouleMinutes = ChronoUnit.MINUTES.between(r.getDate_Entree(), r.getDate_Sortie());

			double Frais = 0;

			Frais = r.getVehicule().getType().getTarif_minute() * TempsEcouleMinutes;
			r.setFrais(Frais);
			r.setPersonnel(persoEnCours);

			reservationrepo.save(r);

			ra.addFlashAttribute("message", "Paiement de " + Frais + " avec success.");

		} else {
			ra.addFlashAttribute("message", "Le vehicule est en ordre!");
		}
		
		return "redirect:/reservation";
	}

	@GetMapping("/Printreservation")
	public String Impression(@RequestParam long id, Model model) {

		Reservation r = reservationrepo.findById(id).get();
		model.addAttribute("r", r);

		return "FactureR";
	}

}
