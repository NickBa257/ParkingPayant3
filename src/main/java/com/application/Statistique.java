package com.application;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.application.reservation.Reservation;

public interface Statistique extends JpaRepository<Reservation, Long> {

	@Query(value = "(select r.frais from reservation r where r.frais!=0 and r.date_entree like %?1%) union (select a.frais from Abonnement a where a.etat=true and a.debut like %?1%) ", nativeQuery = true)
	Double RevenuJournalier(String date);

	@Query(value = "select count(a.id_abonnement) from Abonnement a where a.etat=true ", nativeQuery = true)
	int NbreAbonne();

	@Query(value = "select count(r.id_reservation) from Reservation r where r.frais=0 and r.date_entree like %?1% ", nativeQuery = true)
	int NbreReservation(String date);
	
	@Query("SELECT count(p.id) FROM Place p LEFT JOIN Abonnement a ON p.id = a.place.id LEFT JOIN Reservation r ON p.id = r.place.id WHERE (a.place IS NULL  OR a.Etat = false) AND (r.place IS NULL OR r.Frais != 0) ")
	public int nbrePlaceDispo();

}
