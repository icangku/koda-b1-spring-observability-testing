package com.koda.tiket.interfaces;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.koda.tiket.models.Ticket;

public interface TicketRepository {
  Optional<Ticket> findById(long id);

  List<Ticket> findAfter(long afterId, int limit);

  Ticket create(String name, BigDecimal price, int stock);

  boolean insertIfAbsent(Ticket ticket);

  Optional<Ticket> update(Ticket ticket);

  boolean deleteById(long id);
}
