package com.project.savecurlresult.util;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ParamFileReader {
  public static final String FILE_PATH = "src/main/resources/params.txt";
  public static final String ERROR_READING_PARAMS_FILE = "Error reading params file";

  public Map<String, String> execute() {
    try {
      List<String> lines = Files.readAllLines(Path.of(FILE_PATH));
      Map<String, String> params = new HashMap<>();

      for (String line : lines) {
        line = line.trim();

        if (line.isEmpty()) {
          continue;
        }

        String[] parts = line.split("=", 2);
        if (parts.length == 2) {
          params.put(parts[0].trim(), parts[1].trim());
        }
      }

      return params;

    } catch (final IOException e) {
      throw new RuntimeException(ERROR_READING_PARAMS_FILE, e);
    }
  }
}
