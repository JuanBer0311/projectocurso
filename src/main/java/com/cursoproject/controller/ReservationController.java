package com.cursoproject.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursoproject.entity.Reservation;
import com.cursoproject.exception.BusinessRuleViolationException;
import com.cursoproject.exception.ReservationNotFoundException;
import com.cursoproject.service.ReservaService;

@RestController
@RequestMapping("/reservas")
public class ReservationController {

	private final ReservaService reservaService;

	public ReservationController(ReservaService reservaService) {
		this.reservaService = reservaService;
	}

	@GetMapping
	public ResponseEntity<List<Reservation>> getAllReservations() {
		return ResponseEntity.ok(reservaService.getAllReservations());
	}

	@PostMapping
	public ResponseEntity<Reservation> createReservation(@RequestBody CreateReservationRequest request) {
		Reservation createdReservation = reservaService.createReservation(request.customerName(), request.date(), request.time(),
				request.service());
		return ResponseEntity.status(HttpStatus.CREATED).body(createdReservation);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelReservation(@PathVariable Long id) {
		reservaService.cancelReservation(id);
		return ResponseEntity.noContent().build();
	}

	@ExceptionHandler(BusinessRuleViolationException.class)
	public ResponseEntity<String> handleBusinessRuleViolation(BusinessRuleViolationException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(ReservationNotFoundException.class)
	public ResponseEntity<String> handleReservationNotFound(ReservationNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	public record CreateReservationRequest(
			String customerName,
			LocalDate date,
			LocalTime time,
			String service) {
	}
}
