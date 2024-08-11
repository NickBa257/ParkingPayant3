package com.application.reservation;

import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.application.abonnement.Abonnement;
import com.application.abonnement.AbonnementRepo;
import com.application.vehicule.Vehicule;
import com.application.vehicule.VehiculeRepo;

@Controller
public class ReservationController {

	@Autowired
	ReservationRepo reservationrepo;

	@Autowired
	AbonnementRepo abonnementrepo;

	@Autowired
	VehiculeRepo vehiculerepo;

	public ArrayList<Reservation> ListeReservation() {
		return (ArrayList<Reservation>) reservationrepo.findAll();
	}

	public ArrayList<Abonnement> ListeAbonne() {
		return (ArrayList<Abonnement>) abonnementrepo.findAll();
	}

	public ArrayList<Vehicule> ListeVehicule() {
		return (ArrayList<Vehicule>) vehiculerepo.findAll();
	}

	@GetMapping("/reservation")
	public String pageReservation(Model model) {

		model.addAttribute("tabReservation", ListeReservation());
		model.addAttribute("tabVehicule", ListeVehicule());

		return "Reservation";
	}

	@PostMapping("/Areservation")
	public String AjoutReservation(@RequestParam("vehicule") String nV) {

		Reservation r = null;

		Vehicule v = vehiculerepo.ChercherParImmatriculation(nV);

		if (v == null) {
			return "redirect:/reservation";
		}

		Abonnement a = abonnementrepo.RechercheVoiture(v.getId());

		if (a != null) {
			r = new Reservation();
			r.setAbonnement(a);

			reservationrepo.save(r);

		} else {
			r = new Reservation(v);
			reservationrepo.save(r);
		}
		return "redirect:/reservation";
	}

	@GetMapping("/Payreservation")
	public String Payement(@RequestParam long id) {

		Reservation r = reservationrepo.findById(id).get();
		
		if(r.getFrais()==0) {
			
			r.setDate_Sortie(new Date());
			
			long TempsEcoulesMilli = (r.getDate_Sortie().getTime()) - (r.getDate_Entree().getTime());

			long TempsEcouleMinutes = TimeUnit.MILLISECONDS.toMinutes(TempsEcoulesMilli);
			
			System.out.println(TempsEcouleMinutes);
			
			double Frais = 0;
			
			if (r.getAbonnement() != null) {
				
				Frais = r.getAbonnement().getVehicule().getType().getTarif_Abonne()*TempsEcouleMinutes;
				r.setFrais(Frais);
				
			} else {
				
				Frais = r.getVehicule().getType().getTarif_minute()*TempsEcouleMinutes;
				r.setFrais(Frais);
			}

			reservationrepo.save(r);
		}
	
		return "redirect:/reservation";
	}

}
