package com.application.type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Type {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idType")
	private int id;
	
	@Column(nullable=false)
	private String Designation;
	
	@Column(nullable=false)
	private double Tarif_minute;
	
	@Column(nullable=false)
	private double Tarif_Abonnement;

	public Type() {

	}

	public Type(int id, String designation, double tarif_minute, double tarif_Abonnement) {
		super();
		this.id = id;
		Designation = designation;
		Tarif_minute = tarif_minute;
		Tarif_Abonnement = tarif_Abonnement;
	}

	public Type(String designation, double tarif_minute, double tarif_Abonnement) {
		super();
		Designation = designation;
		Tarif_minute = tarif_minute;
		Tarif_Abonnement = tarif_Abonnement;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDesignation() {
		return Designation;
	}

	public void setDesignation(String designation) {
		Designation = designation;
	}

	public double getTarif_minute() {
		return Tarif_minute;
	}

	public void setTarif_minute(double tarif_minute) {
		Tarif_minute = tarif_minute;
	}

	public double getTarif_Abonnement() {
		return Tarif_Abonnement;
	}

	public void setTarif_Abonnement(double tarif_Abonnement) {
		Tarif_Abonnement = tarif_Abonnement;
	}

}
