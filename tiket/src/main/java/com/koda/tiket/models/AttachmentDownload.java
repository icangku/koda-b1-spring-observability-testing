package com.koda.tiket.models;

import org.springframework.core.io.Resource;

public record AttachmentDownload(
    TicketAttachment metadata, Resource resource) {

}
