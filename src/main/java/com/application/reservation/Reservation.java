package com.application.reservation;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import com.application.abonnement.Abonnement;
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
	@Column(name="idReservation")
	private long id;
	
	@DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@CreationTimestamp
	private Date Date_Entree;
	
	@DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date Date_Sortie;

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
	
	public Reservation(Vehicule vehicule) {
	  this.vehicule=vehicule;
	}
	
	public Reservation(Date date_Entree, Date date_Sortie, double frais, Vehicule vehicule, Abonnement abonnement) {
		super();
		Date_Entree = date_Entree;
		Date_Sortie = date_Sortie;
		Frais = frais;
		this.vehicule = vehicule;
		this.abonnement = abonnement;
	}

	public Reservation(long id, Date date_Entree, Date date_Sortie, double frais, Vehicule vehicule,Abonnement abonnement) {
		super();
		this.id = id;
		Date_Entree = date_Entree;
		Date_Sortie = date_Sortie;
		Frais = frais;
		this.vehicule = vehicule;
		this.abonnement = abonnement;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getDate_Entree() {
		return Date_Entree;
	}

	public void setDate_Entree(Date date_Entree) {
		Date_Entree = date_Entree;
	}

	public Date getDate_Sortie() {
		return Date_Sortie;
	}

	public void setDate_Sortie(Date date_Sortie) {
		Date_Sortie = date_Sortie;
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

	public Abonnement getAbonnement() {
		return abonnement;
	}

	public void setAbonnement(Abonnement abonnement) {
		this.abonnement = abonnement;
	}

}
