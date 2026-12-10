package com.koda.tiket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.tiket.common.aspect.TrackExecutionTime;
import com.koda.tiket.config.TicketProperties;
import com.koda.tiket.exception.InvalidTicketRequestException;
import com.koda.tiket.exception.TicketRuleValidationException;
import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.models.Ticket;
import com.koda.tiket.models.TicketPage;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
  private final TicketRepository repo;
  private final TicketProperties properties;

  public Optional<Ticket> findByIdViaSelfInvocation(long id) {
    return this.findById(id);
  }

  @TrackExecutionTime
  public Optional<Ticket> findById(long id) {
    if (id <= 0)
      throw new InvalidTicketRequestException("id <=0");
    return repo.findById(id);
  }

  @TrackExecutionTime
  public TicketPage findPage(long afterId, int size) {
    if (afterId < 0) {
      throw new InvalidTicketRequestException("Must be positive");
    }

    if (size < 1 || size > properties.maxPageSize()) {
      throw new InvalidTicketRequestException("Page size must be between 1 and 100");
    }

    List<Ticket> results = repo.findAfter(afterId, size + 1);

    boolean hasMore = results.size() > size;
    List<Ticket> tickets = hasMore ? results.subList(0, size) : results;
    Long nextCursor = hasMore ? tickets.getLast().id() : null;

    return new TicketPage(tickets, nextCursor);
  }

  @TrackExecutionTime
  public Optional<Ticket> update(long id, String name, BigDecimal price, int stock) {
    validateId(id);
    validatePrice(price);
    Ticket replacement = new Ticket(id, normalizeName(name), price, stock);
    return repo.update(replacement);
  }

  @TrackExecutionTime
  public boolean deleteById(long id) {
    validateId(id);
    return repo.deleteById(id);
  }

  @TrackExecutionTime
  public Ticket create(String name, BigDecimal price, int stock) {
    validatePrice(price);
    String normalizedName = normalizeName(name);
    return repo.create(normalizedName, price, stock);
  }

  private void validatePrice(BigDecimal price) {
    if (price == null || price.compareTo(properties.minPrice()) < 0) {
      throw new TicketRuleValidationException("Minimum product price is IDR 1000");
    }
  }

  private String normalizeName(String name) {
    return name == null ? null : name.strip();
  }

  private void validateId(long id) {
    if (id <= 0) {
      throw new InvalidTicketRequestException("Product ID <= 0");
    }
  }
}
