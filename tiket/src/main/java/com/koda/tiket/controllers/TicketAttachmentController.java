package com.koda.tiket.controllers;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import com.koda.tiket.dtos.TicketAttachmentResponse;
import com.koda.tiket.services.TicketAttachmentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Profile("dev")
@Tag(name = "Ticket Attachment", description = "Ticket upload and Download API")
@RestController
@RequestMapping("api/v1/tickets/{ticketId}/attachments")
@RequiredArgsConstructor
public class TicketAttachmentController {
  private final TicketAttachmentService service;

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<TicketAttachmentResponse> upload(@PathVariable("ticketId") long ticketId,
      @RequestParam("file") MultipartFile file) {
    var attachment = service.upload(ticketId, file);
    URI location = UriComponentsBuilder.fromPath("/api/v1/tickets/{ticketId}" + "/attachments/{fileId}/download")
        .buildAndExpand(ticketId, attachment.id())
        .toUri();

    return ResponseEntity.created(location).body(TicketAttachmentResponse.from(attachment));
  }

  @GetMapping("/{fileId}/download")
  public ResponseEntity<Resource> download(@PathVariable("ticketId") long ticketId,
      @PathVariable("fileId") UUID fileId) {
    var result = service.download(ticketId, fileId);
    var metadata = result.metadata();

    String disposition = ContentDisposition.attachment().filename(metadata.originalFilename(), StandardCharsets.UTF_8)
        .build().toString();

    return ResponseEntity.ok()

        .contentType(MediaType.parseMediaType(metadata.contentType()))
        .contentLength(metadata.fileSize())
        .header(HttpHeaders.CONTENT_DISPOSITION, disposition)
        // .header("X-Content-Type-Options", "nosniff")
        .cacheControl(CacheControl.noStore())
        .body(result.resource());
  }

}
