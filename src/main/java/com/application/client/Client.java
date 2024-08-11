package com.application.client;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idClient")
	private long id;
	
	@Column(nullable=false)
	private String Nom;
	
	@Column(nullable=false)
	private String Adresse;

	public Client() {
		super();
	}

	public Client(long id, String nom, String adresse) {
		super();
		this.id = id;
		Nom = nom;
		Adresse = adresse;
	}

	public Client(String nom, String adresse) {
		super();
		Nom = nom;
		Adresse = adresse;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNom() {
		return Nom;
	}

	public void setNom(String nom) {
		Nom = nom;
	}

	public String getAdresse() {
		return Adresse;
	}

	public void setAdresse(String adresse) {
		Adresse = adresse;
	}

	@Override
	public String toString() {
		return "Client [id=" + id + ", Nom=" + Nom + ", Adresse=" + Adresse + "]";
	}

}
