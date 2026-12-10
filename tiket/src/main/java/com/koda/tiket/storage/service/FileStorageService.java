package com.koda.tiket.storage.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.UUID;

import org.springframework.core.io.Resource;

public interface FileStorageService {
  void initialize() throws IOException;

  void store(UUID fileId, Path validatedFile) throws IOException;

  Resource load(UUID fileId) throws IOException;

  void delete(UUID fileId) throws IOException;

}
