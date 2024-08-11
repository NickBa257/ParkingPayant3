package com.application.abonnement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AbonnementRepo extends JpaRepository<Abonnement,Long> {

	@Query("select a from Abonnement a where a.vehicule.id=?1")
	public Abonnement RechercheVoiture(long idVehicule);
}
