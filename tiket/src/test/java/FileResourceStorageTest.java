
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class FileResourceStorageTest {
  @TempDir
  Path tempDirectory;

  @Test
  void shouldCopyFileUsingStreaming() throws IOException {
    Path source = tempDirectory.resolve("source.txt");
    Path destination = tempDirectory.resolve("destination.txt");

    Files.writeString(source, "Store File Storage");
    try (
        InputStream input = Files.newInputStream(source);
        OutputStream output = Files.newOutputStream(destination, StandardOpenOption.CREATE_NEW);) {
      byte[] buffer = new byte[8192];
      int bytesRead;

      while ((bytesRead = input.read(buffer)) != -1) {
        output.write(buffer, 0, bytesRead);
      }
    }
    assertEquals(-1L, Files.mismatch(source, destination));
  }

  @Test
  void shouldCopyFileUsingBuiltInMethod() throws IOException {
    Path source = tempDirectory.resolve(
        "built-in-source.txt");

    Path destination = tempDirectory.resolve(
        "built-in-destination.txt");

    Files.writeString(
        source,
        "KodaStore Built-in File Processing");

    try (InputStream input = Files.newInputStream(source)) {

      Files.copy(input, destination);
    }

    assertTrue(Files.exists(destination));

    assertEquals(-1L, Files.mismatch(source, destination));

  }
}
