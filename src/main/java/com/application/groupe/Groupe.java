package com.application.groupe;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Groupe {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idGroupe")
	private int id;
	
	@Column(nullable=false)
	private String Designation;
	private String Description;

	public Groupe() {
		super();
	}

	public Groupe(int id, String designation, String description) {
		super();
		this.id = id;
		Designation = designation;
		Description = description;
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

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	@Override
	public String toString() {
		return "Groupe [id=" + id + ", Designation=" + Designation + ", Description=" + Description + "]";
	}

}
