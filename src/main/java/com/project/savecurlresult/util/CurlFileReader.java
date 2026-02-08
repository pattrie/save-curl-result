package com.project.savecurlresult.util;

import static org.apache.commons.lang3.StringUtils.isNotBlank;

import com.project.savecurlresult.domain.CurlEntry;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CurlFileReader {
  public static final String FILE_PATH = "src/main/resources/curls.ps1";
  public static final String FILE_NAME_CURL = "#File name:";
  public static final String ERROR_READING_FILE = "Error reading file %s\n";

  public List<CurlEntry> execute() {
    List<String> lines = getLinesFromFile();
    return getCurlEntries(lines);
  }

  private List<String> getLinesFromFile() {
    try {
      return Files.readAllLines(Path.of(FILE_PATH));
    } catch (final IOException e) {
      throw new RuntimeException(String.format(ERROR_READING_FILE, FILE_PATH), e);
    }
  }

  private List<CurlEntry> getCurlEntries(final List<String> lines) {
    final List<CurlEntry> result = new ArrayList<>();
    String currentFileName = null;

    for (String line : lines) {
      line = line.trim();

      if (line.isEmpty()) {
        continue;
      }

      if (line.startsWith(FILE_NAME_CURL)) {
        currentFileName = line.replace(FILE_NAME_CURL, "").trim();
      } else if (line.startsWith("curl") && isNotBlank(currentFileName)) {
        result.add(new CurlEntry(currentFileName, line));
        currentFileName = null;
      }
    }

    return result;
  }
}
