package com.application.reservation;

import com.application.abonnement.Abonnement;
import com.application.vehicule.Vehicule;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Reservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String Date_Entree;
	private String Date_Sortie;
	private double Frais;

	@ManyToOne
	@JoinColumn(name = "idVehicule")
	private Vehicule vehicule;
	
	@ManyToOne
	@JoinColumn(name = "idAbonnement")
	private Abonnement abonnement;


	public Reservation() {
		super();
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


}
