package com.application.abonnement;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.application.client.Client;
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
	@JoinColumn(name = "idVehicule",nullable=false)
	private Vehicule vehicule;

	@ManyToOne
	@JoinColumn(name = "idClient",nullable=false)
	private Client client;

	@DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Column(nullable=false)
	private Date Date;
	
	private boolean Etat;

	public Abonnement() {
		super();
	}

	public Abonnement(Vehicule vehicule, Client client) {
		this.vehicule = vehicule;
		this.client = client;
		this.Date = new Date();
		Etat = true;
	}

	public Abonnement(long id, Vehicule vehicule, Client client) {
		this.id = id;
		this.vehicule = vehicule;
		this.client = client;
		this.Date = new Date();
		Etat = true;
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

	public Date getDate() {
		return Date;
	}

	public void setDate(Date date) {
		this.Date = date;
	}

	public boolean isEtat() {
		return Etat;
	}

	public void setEtat(boolean etat) {
		Etat = etat;
	}

}
