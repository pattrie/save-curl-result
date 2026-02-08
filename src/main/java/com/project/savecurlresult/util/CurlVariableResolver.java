package com.project.savecurlresult.util;

import com.project.savecurlresult.domain.CurlEntry;
import com.project.savecurlresult.domain.ExecutionContext;

import java.util.Map;

public class CurlVariableResolver {

  public CurlEntry execute(final CurlEntry entry, final ExecutionContext context) {
    String curl = entry.curlCommand();

    for (Map.Entry<String, String> param : context.getAll().entrySet()) {
      String placeholder = "{{" + param.getKey() + "}}";
      curl = curl.replace(placeholder, param.getValue());
    }

    return new CurlEntry(entry.fileName(), curl);
  }
}
