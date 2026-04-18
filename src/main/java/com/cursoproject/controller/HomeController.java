package com.cursoproject.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public ResponseEntity<Void> home() {
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.LOCATION, "/swagger-ui.html");
		return new ResponseEntity<>(headers, HttpStatus.FOUND);
	}
}
