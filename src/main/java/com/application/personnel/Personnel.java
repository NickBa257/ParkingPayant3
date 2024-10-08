package com.application.personnel;

import com.application.groupe.Groupe;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Personnel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idPersonnel")
	private int id;
	
	@Column(nullable=false)
	private String Nom;
	
	private String Adresse;
	
	@Column(nullable=false)
	private String NU;
	
	@Column(nullable=false)
	private String MDP;

	@ManyToOne
	@JoinColumn(name = "idGroupe",nullable=false)
	private Groupe groupe;

	public Personnel() {
		super();
	}

	public Personnel(String nom, String adresse, String nU, String mDP, Groupe groupe) {
		super();
		Nom = nom;
		Adresse = adresse;
		NU = nU;
		MDP = mDP;
		this.groupe = groupe;
	}

	public Personnel(int id, String nom, String adresse, String nU, String mDP, Groupe groupe) {
		super();
		this.id = id;
		Nom = nom;
		Adresse = adresse;
		NU = nU;
		MDP = mDP;
		this.groupe = groupe;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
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

	public String getNU() {
		return NU;
	}

	public void setNU(String nU) {
		NU = nU;
	}

	public String getMDP() {
		return MDP;
	}

	public void setMDP(String mDP) {
		MDP = mDP;
	}

	public Groupe getGroupe() {
		return groupe;
	}

	public void setGroupe(Groupe groupe) {
		this.groupe = groupe;
	}

	@Override
	public String toString() {
		return "Personnel [id=" + id + ", Nom=" + Nom + ", Adresse=" + Adresse + ", NU=" + NU + ", MDP=" + MDP
				+ ", groupe=" + groupe + "]";
	}

}
