package com.application.reservation;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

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
public class Reservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idReservation")
	private long id;

	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime Date_Entree;

	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime Date_Sortie;

	private double Frais;

	@ManyToOne
	@JoinColumn(name = "idVehicule", nullable = false)
	private Vehicule vehicule;

	@ManyToOne
	@JoinColumn(name = "idPlace", nullable = false)
	private Place place;

	@ManyToOne
	@JoinColumn(name = "idPersonnel")
	private Personnel personnel;

	public Reservation() {
		super();
	}

	public Reservation(Vehicule vehicule, Place place) {
		this.vehicule = vehicule;
		this.place = place;
		Date_Entree = LocalDateTime.now();
	}

	public Reservation(long id, LocalDateTime date_Entree, LocalDateTime date_Sortie, double frais, Vehicule vehicule,
			Place place) {
		super();
		this.id = id;
		Date_Entree = date_Entree;
		Date_Sortie = date_Sortie;
		Frais = frais;
		this.vehicule = vehicule;
		this.place = place;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public double getFrais() {
		return Frais;
	}

	public void setFrais(double frais) {
		Frais = frais;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	public void setVehicule(Vehicule vehicule) {
		this.vehicule = vehicule;
	}

	public LocalDateTime getDate_Entree() {
		return Date_Entree;
	}

	public void setDate_Entree(LocalDateTime date_Entree) {
		Date_Entree = date_Entree;
	}

	public LocalDateTime getDate_Sortie() {
		return Date_Sortie;
	}

	public void setDate_Sortie(LocalDateTime date_Sortie) {
		Date_Sortie = date_Sortie;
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
