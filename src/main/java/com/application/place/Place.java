package com.application.place;

import com.application.bloc.Bloc;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Place {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idPlace")
	private int id;
	
	@Column(nullable=false,unique=true)
	private String Numero;
	private double Longeur;
	private double Largeur;

	@ManyToOne
	@JoinColumn(name = "idBloc",nullable=false)
	private Bloc bloc;

	public Place() {
		super();
	}

	public Place(String numero, double longeur, double largeur, Bloc bloc) {
		super();
		Numero = numero;
		Longeur = longeur;
		Largeur = largeur;
		this.bloc = bloc;
	}

	public Place(int id, String numero, double longeur, double largeur, Bloc bloc) {
		super();
		this.id = id;
		Numero = numero;
		Longeur = longeur;
		Largeur = largeur;
		this.bloc = bloc;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNumero() {
		return Numero;
	}

	public void setNumero(String numero) {
		Numero = numero;
	}

	public double getLongeur() {
		return Longeur;
	}

	public void setLongeur(double longeur) {
		Longeur = longeur;
	}

	public double getLargeur() {
		return Largeur;
	}

	public void setLargeur(double largeur) {
		Largeur = largeur;
	}

	public Bloc getBloc() {
		return bloc;
	}

	public void setBloc(Bloc bloc) {
		this.bloc = bloc;
	}
}
