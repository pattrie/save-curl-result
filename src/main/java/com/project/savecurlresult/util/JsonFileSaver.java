package com.project.savecurlresult.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.stereotype.Component;

@Component
public class JsonFileSaver {
  public static final String JSON_FILE_TYPE = ".json";
  public static final String FILE_PATH = "src/main/resources/saved-files/";
  public static final String REGEX_ESPECIAL_CHARACTERS = "[^a-zA-Z0-9-_ ]";
  public static final String ERROR_WRITING_FILE = "Error writing file %s\n";
  public static final String SAVED_FILE = "Saved file: ";

  public void execute(final String fileName, final String jsonBody) {
    final String safeName = fileName.replaceAll(REGEX_ESPECIAL_CHARACTERS, "");
    final Path path = Path.of(FILE_PATH + safeName + JSON_FILE_TYPE);

    try {
      Files.writeString(path, jsonBody);
    } catch (final IOException e) {
      throw new RuntimeException(String.format(ERROR_WRITING_FILE, fileName), e);
    }

    System.out.println(SAVED_FILE + path);
  }
}
