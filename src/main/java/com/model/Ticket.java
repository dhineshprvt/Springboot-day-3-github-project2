package com.day3.model;

public class Ticket {

    private int ticketId;
    private String customerName;
    private String issue;
    private String status;

    public Ticket(int ticketId, String customerName, String issue, String status) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.issue = issue;
        this.status = status;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getIssue() {
        return issue;
    }

    public String getStatus() {
        return status;
    }

    public void displayTicket() {
        System.out.println("Ticket ID : " + ticketId);
        System.out.println("Customer  : " + customerName);
        System.out.println("Issue     : " + issue);
        System.out.println("Status    : " + status);
        System.out.println("----------------------------");
    }
}