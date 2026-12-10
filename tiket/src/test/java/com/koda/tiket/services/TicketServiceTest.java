package com.koda.tiket.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.koda.tiket.config.TicketProperties;
import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.models.Ticket;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
  @Mock
  private TicketRepository repository;
  private TicketService service;

  @BeforeEach
  void setup() {
    TicketProperties properties = new TicketProperties(
        new BigDecimal("1000"), 20);

    service = new TicketService(repository, properties);
  }

  @Test
  void shouldReturnTicketWhenIdExists() {
    // Arrange
    Ticket product = new Ticket(
        1L,
        "Keyboard",
        new BigDecimal("30000"), 5);

    when(repository.findById(1L))
        .thenReturn(Optional.of(product));

    // ACT
    Optional<Ticket> result = service.findById(1L);

    // Assert
    assertTrue(result.isPresent());
    assertEquals(product, result.orElseThrow());

    verify(repository).findById(1L);
  }

  // Ticket NOT FOUND
  @Test
  void shouldReturnEmptyWhenTicketDoesNotExists() {
    // Arrange
    when(repository.findById(999L))
        .thenReturn(Optional.empty());
    // Act
    Optional<Ticket> result = service.findById(999L);

    // Assert
    assertTrue(result.isEmpty());
    verify(repository).findById(999L);
  }
  // @ParameterizedTest
  // @ValueSource(longs = {0L, -100L, 500L, 999L})
}
