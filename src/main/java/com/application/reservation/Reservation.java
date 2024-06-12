package com.application.reservation;

import java.util.ArrayList;

import com.application.paiement.Paiement;
import com.application.place.Place;
import com.application.vehicule.Vehicule;

//@Entity
public class Reservation {

	//@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String Date_Entree;

	//@OneToMany
	//@JoinColumn(name = "Immatriculation")
	private Vehicule vehicule;

	//@OneToMany
	//@JoinColumn(name = "idPlace")
	private Place place;
	
	//@ManyToOne
	ArrayList<Paiement>tabPaiement = new ArrayList<>();

	public Reservation() {
		super();
	}

	public Reservation(long id, String date_Entree, Vehicule vehicule, Place place) {
		this.id = id;
		Date_Entree = date_Entree;
		this.vehicule = vehicule;
		this.place = place;
	}

	public Reservation(String date_Entree, Vehicule vehicule, Place place) {
		Date_Entree = date_Entree;
		this.vehicule = vehicule;
		this.place = place;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDate_Entree() {
		return Date_Entree;
	}

	public void setDate_Entree(String date_Entree) {
		Date_Entree = date_Entree;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	public void setVehicule(Vehicule vehicule) {
		this.vehicule = vehicule;
	}

	public Place getPlace() {
		return place;
	}

	public void setPlace(Place place) {
		this.place = place;
	}

}
