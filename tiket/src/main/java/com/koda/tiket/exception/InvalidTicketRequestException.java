package com.koda.tiket.exception;

public class InvalidTicketRequestException extends RuntimeException {
  public InvalidTicketRequestException(String message) {
    super(message);
  }
}
