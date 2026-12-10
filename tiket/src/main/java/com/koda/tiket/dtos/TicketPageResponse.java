package com.koda.tiket.dtos;

import java.util.List;

import com.koda.tiket.models.TicketPage;

public record TicketPageResponse(List<TicketResponse> tickets, Long nextCursor, boolean hasMore) {
  public static TicketPageResponse from(TicketPage page) {
    List<TicketResponse> tickets = page.tickets().stream().map(TicketResponse::from).toList();
    return new TicketPageResponse(tickets, page.nextCursor(), page.hasMore());
  }
}
