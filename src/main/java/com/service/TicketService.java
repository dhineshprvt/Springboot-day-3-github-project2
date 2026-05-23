package com.day3.service;

import com.day3.model.Ticket;

public class TicketService {

    public void createTicket(Ticket ticket) {
        System.out.println("Ticket Created Successfully");
        ticket.displayTicket();
    }

    public void closeTicket(Ticket ticket) {
        System.out.println("Closing Ticket ID : " + ticket.getTicketId());
    }
}