package com.koda.tiket.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
@Primary
public class InMemoryTicket implements TicketRepository {
  private static final Logger log = LoggerFactory.getLogger(InMemoryTicket.class);

  private final ConcurrentNavigableMap<Long, Ticket> tickets = new ConcurrentSkipListMap<>(
      Map.of(1L, new Ticket(1L, "Sukses Bersama Di Umur 20an", new BigDecimal(100000), 200),
          2L, new Ticket(2L, "Sukses Bersama Di Umur 30an", new BigDecimal(200000), 100),
          3L, new Ticket(3L, "Sukses Bersama Di Umur 40an", new BigDecimal(300000), 300),
          4L, new Ticket(4L, "Sukses Bersama Di Umur 50an", new BigDecimal(400000), 400),
          5L, new Ticket(5L, "Sukses Bersama Di Umur 60an", new BigDecimal(500000), 500)));

  private final AtomicLong lastId = new AtomicLong(tickets.lastKey());

  @Override
  public Ticket create(String name, BigDecimal price, int stock) {
    Ticket ticket;
    do {
      long id = lastId.incrementAndGet();
      ticket = new Ticket(id, name, price, stock);
    } while (!insertIfAbsent(ticket));
    return ticket;
  }

  @Override
  public boolean deleteById(long id) {
    return tickets.remove(id) != null;
  }

  @Override
  public List<Ticket> findAfter(long afterId, int limit) {
    if (afterId < 0 || limit < 1 || limit > 101) {
      throw new IllegalArgumentException("Invalid pagination number");
    }

    return tickets.tailMap(afterId, false).values().stream().limit(limit).toList();
  }

  @Override
  public boolean insertIfAbsent(Ticket ticket) {
    Objects.requireNonNull(ticket, "Ticket is required");

    boolean inserted = tickets.putIfAbsent(ticket.id(), ticket) == null;
    if (inserted) {
      lastId.accumulateAndGet(ticket.id(), Math::max);
    }
    return inserted;
  }

  @Override
  public Optional<Ticket> update(Ticket ticket) {
    Objects.requireNonNull(ticket, "Ticket is required");
    Ticket prvTicket = tickets.replace(ticket.id(), ticket);

    return prvTicket == null ? Optional.empty() : Optional.of(ticket);
  }

  @Override
  public Optional<Ticket> findById(long id) {
    return Optional.ofNullable(tickets.get(id));
  }

  @PostConstruct
  void initSeedData() {
    log.info("Ticket Repository initialization with {} tickets", tickets.size());
  }

  @PreDestroy
  public void shutdown() {
    log.info("Ticket Repository shutting down");
  }
}
