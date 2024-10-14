package com.application.bloc;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bloc {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idBloc")
	private int id;
	
	@Column(nullable=false)
	private String Numero;
	

	
	public Bloc(String numero) {
		super();
		Numero = numero;
		
	}

	public Bloc(int id, String numero) {
		super();
		this.id = id;
		Numero = numero;
		
	}

	public Bloc() {
		super();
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

	
}
