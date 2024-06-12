package com.application.bloc;

import com.application.type.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

@Entity
public class Bloc {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idBloc")
	private int id;
	private String Numero;
	
	@Transient
	public int nbrePlace;

	@ManyToOne
	@JoinColumn(name = "idType")
	private Type type;

	public Bloc(String numero, Type type) {
		super();
		Numero = numero;
		this.type = type;
	}

	public Bloc(int id, String numero, Type type) {
		super();
		this.id = id;
		Numero = numero;
		this.type = type;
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

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	public int getNbrePlace() {
		return nbrePlace;
	}

	public void setNbrePlace(int nbrePlace) {
		this.nbrePlace = nbrePlace;
	}

	@Override
	public String toString() {
		return "Bloc [id=" + id + ", Numero=" + Numero + ", nbrePlace=" + nbrePlace + ", type=" + type + "]";
	}

	
}
