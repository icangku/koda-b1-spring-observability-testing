package com.koda.tiket.models;

import java.util.Arrays;
import java.util.Set;

import org.springframework.http.HttpStatus;

import com.koda.tiket.storage.exception.AttachmentException;

public enum AllowedFileType {
  JPEG(
      Set.of("jpg", "jpeg"), ("image/jpeg")),
  PNG(Set.of("png"), ("image/png")),
  DOCX(Set.of("docx"), "application/vnd.openxmlformats-officedocument" + "." + "wordprocessingml.document");

  private final Set<String> extensions;
  private final String contentType;

  AllowedFileType(Set<String> extensions, String contentType) {
    this.extensions = extensions;
    this.contentType = contentType;
  }

  public String contentType() {
    return contentType;
  }

  public static AllowedFileType fromExtension(String extension) {
    return Arrays.stream(values()).filter(type -> type.extensions.contains(extension)).findFirst()
        .orElseThrow(() -> new AttachmentException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "File extension not allowed"));
  }
}
