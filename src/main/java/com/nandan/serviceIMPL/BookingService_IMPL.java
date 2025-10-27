package com.nandan.serviceIMPL;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;
import com.nandan.service.BookingService;

@Service
public class BookingService_IMPL implements BookingService {

	private Map<Integer, Ticket> ticketMap = new HashMap<>();
	private Integer ticketNum = 101;

	@Override
	public Ticket bookTicket(Passanger passanger) {
		Ticket ticket = new Ticket();
		BeanUtils.copyProperties(passanger, ticket);
		ticket.setTicketCost(550.00);
		ticket.setStatus("CONFIRMED");
		ticket.setTicketNumber(ticketNum);

		ticketMap.put(ticketNum, ticket);
		ticketNum++;
		return ticket;
	}

	@Override
	public Ticket getTicket(Integer ticketNumber) {
		if (ticketMap.containsKey(ticketNumber)) {
			return ticketMap.get(ticketNumber);
		}

		return null;
	}
}
