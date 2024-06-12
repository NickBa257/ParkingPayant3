package com.application.vehicule;

import com.application.type.Type;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vehicule {

	@Id
	private String Immatriculation;
	private String Modele;
	private String Marque;
	private String Couleur;

	@ManyToOne
	@JoinColumn(name = "idType")
	private Type type;

	public Vehicule() {
		super();
	}

	public Vehicule(String immatriculation, String modele, String marque, String couleur, Type type) {
		super();
		Immatriculation = immatriculation;
		Modele = modele;
		Marque = marque;
		Couleur = couleur;
		this.type = type;
	}

	public String getImmatriculation() {
		return Immatriculation;
	}

	public void setImmatriculation(String immatriculation) {
		Immatriculation = immatriculation;
	}

	public String getMarque() {
		return Marque;
	}

	public void setMarque(String marque) {
		Marque = marque;
	}

	public String getCouleur() {
		return Couleur;
	}

	public void setCouleur(String couleur) {
		Couleur = couleur;
	}

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	public String getModele() {
		return Modele;
	}

	public void setModele(String modele) {
		Modele = modele;
	}

}
