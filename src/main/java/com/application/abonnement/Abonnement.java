package com.application.abonnement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.format.annotation.DateTimeFormat;

import com.application.client.Client;
import com.application.personnel.Personnel;
import com.application.place.Place;
import com.application.vehicule.Vehicule;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Abonnement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idAbonnement")
	private long id;

	@ManyToOne
	@JoinColumn(name = "idVehicule", nullable = false)
	private Vehicule vehicule;

	@ManyToOne
	@JoinColumn(name = "idClient", nullable = false)
	private Client client;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate debut;

	@Column(nullable = false)
	private int periode;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate fin;

	private boolean Etat;

	private double Frais;

	@ManyToOne
	@JoinColumn(name = "idPlace", nullable = false)
	private Place place;

	@ManyToOne
	@JoinColumn(name = "idPersonnel")
	private Personnel personnel;

	public Abonnement() {
		super();
	}

	public Abonnement(Vehicule vehicule, Client client, int p, Place place) {
		this.vehicule = vehicule;
		this.client = client;
		periode = p;
		debut = LocalDate.now();
		fin = debut.plusMonths(periode);

		if (ChronoUnit.DAYS.between(debut, fin) > 0) {
			Etat = true;
		} else {
			Etat = false;
		}
		this.place = place;
	}

	public Abonnement(long id, Vehicule vehicule, Client client, int p, Place place) {
		this.id = id;
		this.vehicule = vehicule;
		this.client = client;
		periode = p;
		debut = LocalDate.now();
		fin = debut.plusMonths(periode);

		if (ChronoUnit.DAYS.between(debut, fin) > 0) {
			Etat = true;
		} else {
			Etat = false;
		}

		this.place = place;
	}

	public Abonnement(long id, Vehicule vehicule, Client client, LocalDate debut, int periode, LocalDate fin,
			boolean etat, double frais, Place place) {
		this.id = id;
		this.vehicule = vehicule;
		this.client = client;
		this.debut = debut;
		this.periode = periode;
		this.fin = fin;
		if (ChronoUnit.DAYS.between(debut, fin) > 0) {
			Etat = true;
		} else {
			Etat = false;
		}
		Frais = frais;
		this.place = place;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	public void setVehicule(Vehicule vehicule) {
		this.vehicule = vehicule;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public int getPeriode() {
		return periode;
	}

	public void setPeriode(int periode) {
		this.periode = periode;
	}

	public LocalDate getDebut() {
		return debut;
	}

	public void setDebut(LocalDate debut) {
		this.debut = debut;
	}

	public boolean isEtat() {
		return Etat;
	}

	public void setEtat(boolean etat) {
		Etat = etat;
	}

	public LocalDate getFin() {
		return fin;
	}

	public void setFin(LocalDate fin) {
		this.fin = fin;
	}

	public double getFrais() {
		return Frais;
	}

	public void setFrais(double frais) {
		Frais = frais;
	}

	public Place getPlace() {
		return place;
	}

	public void setPlace(Place place) {
		this.place = place;
	}

	public Personnel getPersonnel() {
		return personnel;
	}

	public void setPersonnel(Personnel personnel) {
		this.personnel = personnel;
	}

}
