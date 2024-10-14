package com.application.place;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PlaceRepo extends JpaRepository<Place, Integer> {

	@Query("select p from Place p where p.Numero=?1 ")
	public Place recherchePlaceParDesignation(String place);

	@Query("SELECT p FROM Place p LEFT JOIN Abonnement a ON p.id = a.place.id LEFT JOIN Reservation r ON p.id = r.place.id WHERE (a.place IS NULL  OR a.Etat = false) AND (r.place IS NULL OR r.Frais != 0) ")
	public List<Place> placesDisponibles();
}
