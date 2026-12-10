package com.koda.tiket.controllers;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.koda.tiket.dtos.TicketPageResponse;
import com.koda.tiket.dtos.TicketRequest;
import com.koda.tiket.dtos.TicketResponse;
import com.koda.tiket.services.TicketService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

// @CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("api/v1/tickets")
public class TicketController {
  private final TicketService tService;

  public TicketController(TicketService tService) {
    this.tService = tService;
  }

  @PostMapping
  public ResponseEntity<TicketResponse> create(
      @Valid @RequestBody TicketRequest request) {
    var ticket = tService.create(request.name(), request.price(), request.stock());
    URI location = UriComponentsBuilder.fromPath("/api/v1/tickets/{id}")
        .buildAndExpand(ticket.id())
        .toUri();

    return ResponseEntity.created(location).body(TicketResponse.from(ticket));
  }

  @GetMapping
  public ResponseEntity<TicketPageResponse> findPage(
      @RequestParam(name = "afterId", defaultValue = "0") @PositiveOrZero long afterId,
      @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(100) int size) {
    var page = tService.findPage(afterId, size);
    var response = TicketPageResponse.from(page);

    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<TicketResponse> update(
      @PathVariable("id") @Positive long id,
      @Valid @RequestBody TicketRequest request) {

    return ResponseEntity
        .of(tService.update(id, request.name(), request.price(), request.stock()).map(TicketResponse::from));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(
      @PathVariable("id") @Positive long id) {
    boolean deleted = tService.deleteById(id);

    return deleted
        ? ResponseEntity.noContent().build()
        : ResponseEntity.notFound().build();
  }

  @GetMapping("find/{id}")
  public ResponseEntity<TicketResponse> findById(@PathVariable long id) {
    if (id <= 0)
      return ResponseEntity.badRequest().build();

    return ResponseEntity.of(tService.findById(id).map(TicketResponse::from));
  }

}
