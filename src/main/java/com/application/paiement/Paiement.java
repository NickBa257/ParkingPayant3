package com.application.paiement;

import com.application.reservation.Reservation;

//@Entity
public class Paiement {

	//@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String Date_Sortie;
	private double Frais;

	//@OneToMany
	//@JoinColumn(name = "idReservation")
	private Reservation reservation;

	public Paiement() {
		super();
	}

	public Paiement(long id, String date_Sortie, double frais, Reservation reservation) {
		super();
		this.id = id;
		Date_Sortie = date_Sortie;
		Frais = frais;
		this.reservation = reservation;
	}

	public Paiement(String date_Sortie, double frais, Reservation reservation) {

		Date_Sortie = date_Sortie;
		Frais = frais;
		this.reservation = reservation;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDate_Sortie() {
		return Date_Sortie;
	}

	public void setDate_Sortie(String date_Sortie) {
		Date_Sortie = date_Sortie;
	}

	public double getFrais() {
		return Frais;
	}

	public void setFrais(double frais) {
		Frais = frais;
	}

	public Reservation getReservation() {
		return reservation;
	}

	public void setReservation(Reservation reservation) {
		this.reservation = reservation;
	}

}
