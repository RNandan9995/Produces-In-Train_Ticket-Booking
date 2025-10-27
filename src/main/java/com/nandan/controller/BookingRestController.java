package com.nandan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;
import com.nandan.service.BookingService;

@RestController
public class BookingRestController {

	@Autowired
	private BookingService service;

	// Method to book ticket
	@PostMapping(value = "/ticket", 
			consumes = {"application/json"}, 
			produces = {"application/json"}

	)
	public ResponseEntity<Ticket> bookTicketData(@RequestBody Passanger passanger) {
		
		System.out.println("Passanger Details:: " + passanger);
		
		Ticket bookTicket = service.bookTicket(passanger);
		return new ResponseEntity<>(bookTicket, HttpStatus.CREATED);

	}

	// Method to get ticket

	@GetMapping(value = "/ticket/{ticketNum}"
			, produces = {"application/json"}
			)
	public Ticket getTicketData(@PathVariable Integer ticketNum) {
		return service.getTicket(ticketNum);
	}
	
	
}
