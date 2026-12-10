package com.koda.tiket.models;

import java.util.List;

public record TicketPage(List<Ticket> tickets, Long nextCursor) {
  public TicketPage {
    tickets = tickets == null ? List.of() : List.copyOf(tickets);
  }

  public boolean hasMore() {
    return nextCursor != null;
  }
}
