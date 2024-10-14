package com.application;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.application.reservation.Reservation;

public interface Statistique extends JpaRepository<Reservation,Long> {
	
	/*@Query(name="(select r.Frais from Reservation r where r.Frais!=0 and r.Date_Entree like '%?1%') union (select a.Frais from Abonnement a where a.Etat=true and a.debut like'%?1%') ",nativeQuery=true)
	double RevenuJournalier(String date);
	
	@Query("select count(a.id) from Abonnement a where a.Etat=true ")
	int NbreAbonne();
	
	@Query("select count(r.id) from Reservation r where r.Frais=0 and r.Date_Entree like '%?1%' ")
	int NbreReservation(String date);*/

}
