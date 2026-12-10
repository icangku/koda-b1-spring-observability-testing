package com.koda.tiket.dtos;

import java.math.BigDecimal;

import com.koda.tiket.models.Ticket;

public record TicketResponse(long id, String name, BigDecimal price, boolean available) {
  public static TicketResponse from(Ticket ticket) {
    return new TicketResponse(ticket.id(), ticket.eventName(), ticket.price(), ticket.stock() > 0);
  }
}
