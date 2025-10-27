package com.nandan.service;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;


public interface BookingService {

	
	public Ticket bookTicket(Passanger passanger);
	
	public Ticket getTicket(Integer ticketNumber);
	
	
}
