package com.application.reservation;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepo  extends JpaRepository<Reservation,Long> {

}
