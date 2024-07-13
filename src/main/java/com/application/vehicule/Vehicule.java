package com.application.vehicule;

import com.application.type.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vehicule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idVehicule")
	private long id;

	@Column(nullable=false,unique = true)
	private String Immatriculation;
	
	@Column(nullable=false)
	private String Modele;
	
	@Column(nullable=false)
	private String Marque;
	
	private String Couleur;

	@ManyToOne
	@JoinColumn(name = "idType",nullable=false)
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

	public Vehicule(long id, String immatriculation, String modele, String marque, String couleur, Type type) {
		super();
		this.id = id;
		Immatriculation = immatriculation;
		Modele = modele;
		Marque = marque;
		Couleur = couleur;
		this.type = type;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	@Override
	public String toString() {
		return "Vehicule [id=" + id + ", Immatriculation=" + Immatriculation + ", Modele=" + Modele + ", Marque="
				+ Marque + ", Couleur=" + Couleur + ", type=" + type + "]";
	}

}
