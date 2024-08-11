package com.application.client;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClientRepo extends JpaRepository<Client, Long> {

	@Query("select c from Client c where c.Nom=?1 ")
	public Client ChercherParNom(String Nom);
}
