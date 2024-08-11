package com.application.vehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface VehiculeRepo  extends JpaRepository<Vehicule,Long> {
	
   @Query("select v from Vehicule v where v.Immatriculation=?1 ")	
   public Vehicule ChercherParImmatriculation(String Immatriculation);
}
