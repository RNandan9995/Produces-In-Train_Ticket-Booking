package com.nandan.response;

import lombok.Data;

@Data
public class Ticket {

	private Integer ticketNumber;
	private String status;
	private Double ticketCost;
	private String trainNumber;
	private String name;
	private String from;
	private String to;
	private String doj;
}
