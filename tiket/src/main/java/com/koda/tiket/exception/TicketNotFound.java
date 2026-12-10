package com.koda.tiket.exception;

public class TicketNotFound extends RuntimeException {
  public TicketNotFound(long id) {
    super("Ticket with ID " + id + " was not found");
  }
}
