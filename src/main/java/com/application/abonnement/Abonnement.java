package com.application.abonnement;

import com.application.client.Client;
import com.application.vehicule.Vehicule;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Abonnement {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long idAbonnement;
	
	@ManyToOne
	@Column(name="idVehicule")
	private Vehicule vehicule;
	
	@ManyToOne
	@Column(name="idClient")
	private Client client;
	
	
	
}
