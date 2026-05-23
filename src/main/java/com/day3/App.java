package com.day3;

import com.day3.model.Ticket;
import com.day3.service.TicketService;
import com.day3.util.TicketUtil;

public class App {

    public static void main(String[] args) {

        TicketUtil.printWelcome();

        Ticket ticket1 = new Ticket(
                101,
                "Dhinesh",
                "Login Issue",
                "Open"
        );

        TicketService service = new TicketService();

        service.createTicket(ticket1);

        service.closeTicket(ticket1);
    }
}