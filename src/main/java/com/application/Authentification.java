package com.application;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.application.personnel.Personnel;

public interface Authentification extends JpaRepository<Personnel,Integer> {
	
	@Query("select p from Personnel p where NU=?1 and MDP=?2 ")
	public Personnel connect(String nu,String mdp);

}
