package com.project.savecurlresult.domain;

import java.util.HashMap;
import java.util.Map;

public class ExecutionContext {
  private final Map<String, String> variables = new HashMap<>();

  public void putAll(final Map<String, String> values) {
    variables.putAll(values);
  }

  public Map<String, String> getAll() {
    return variables;
  }
}
