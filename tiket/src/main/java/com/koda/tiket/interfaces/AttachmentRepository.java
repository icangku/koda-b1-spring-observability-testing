package com.koda.tiket.interfaces;

import java.util.Optional;
import java.util.UUID;

import com.koda.tiket.models.TicketAttachment;

public interface AttachmentRepository {
  boolean insertIfAbsent(TicketAttachment attachment);

  Optional<TicketAttachment> findById(UUID id);
}
