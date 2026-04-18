package com.cursoproject.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cursoproject.entity.Reservation;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {

	boolean existsByReservationDateAndReservationTime(LocalDate reservationDate, LocalTime reservationTime);


}