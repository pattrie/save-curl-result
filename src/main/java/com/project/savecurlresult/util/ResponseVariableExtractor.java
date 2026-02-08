package com.project.savecurlresult.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResponseVariableExtractor {

  private final ObjectMapper mapper = new ObjectMapper();

  public Map<String, String> execute(final String json) {
    try {
      Object root = mapper.readValue(json, Object.class);
      Map<String, String> result = new HashMap<>();

      extractRecursive(root, result);

      return result;

    } catch (final Exception e) {
      System.out.println("Error extracting JSON: " + e.getMessage());
      return Map.of();
    }
  }

  private void extractRecursive(final Object node, final Map<String, String> result) {
    if (node instanceof Map<?, ?> map) {
      for (Map.Entry<?, ?> entry : map.entrySet()) {
        final String key = entry.getKey().toString();
        final Object value = entry.getValue();

        if(!result.containsKey(key)) {
          if (isSimpleValue(value)) {
            result.put(key, value.toString());
          } else {
            extractRecursive(value, result);
          }
        }
      }
    }

    if (node instanceof List<?> list) {
      for (Object item : list) {
        extractRecursive(item, result);
      }
    }
  }

  private boolean isSimpleValue(final Object value) {
    return value instanceof String || value instanceof Number || value instanceof Boolean;
  }
}
