package com.application.place;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PlaceRepo extends JpaRepository<Place, Integer> {

	@Query("select p from Place p where p.Numero=?1 ")
	Place recherchePlaceParDesignation(String place);

	@Query("SELECT p FROM Place p LEFT JOIN Abonnement a ON p.id_place = a.id_place LEFT JOIN Reservation r ON p.id_place = r.id_place WHERE a.id_place IS NULL AND r.id_place IS NULL")
	List<Place> placesDisponibles();
}
