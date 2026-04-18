package com.cursoproject.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cursoproject.entity.Reservation;
import com.cursoproject.entity.ReservationStatus;
import com.cursoproject.exception.BusinessRuleViolationException;
import com.cursoproject.exception.ReservationNotFoundException;
import com.cursoproject.repository.ReservationRepository;

@Service
public class ReservaService {

	private final ReservationRepository reservationRepository;

	public ReservaService(ReservationRepository reservationRepository) {
		this.reservationRepository = reservationRepository;
	}

	@Transactional(readOnly = true)
	public List<Reservation> getAllReservations() {
		return reservationRepository.findAll();
	}

	@Transactional
	public Reservation createReservation(String customerName, LocalDate date, LocalTime time, String service) {
		if (reservationRepository.existsByReservationDateAndReservationTime(date, time)) {
			throw new BusinessRuleViolationException(
					"Ya existe una reserva activa para la fecha y hora indicadas.");
		}
		Reservation reservation = new Reservation();
		reservation.setCustomerName(customerName);
		reservation.setReservationDate(date);
		reservation.setReservationTime(time);
		reservation.setService(service);
		reservation.setStatus(ReservationStatus.ACTIVA);
		return reservationRepository.save(reservation);
	}

	@Transactional
	public void cancelReservation(Long id) {
		Reservation reservation = reservationRepository.findById(id)
				.orElseThrow(() -> new ReservationNotFoundException("No existe una reserva con el id indicado."));
		if (reservation.getStatus() == ReservationStatus.CANCELADA) {
			throw new BusinessRuleViolationException("La reserva ya está cancelada.");
		}
		reservation.setStatus(ReservationStatus.CANCELADA);
		reservationRepository.save(reservation);
	}
}
