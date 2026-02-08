package com.project.savecurlresult.usecase;

import com.project.savecurlresult.domain.CurlEntry;
import com.project.savecurlresult.domain.ExecutionContext;
import com.project.savecurlresult.util.*;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CurlProcessor {
  public void execute() {
    final Map<String, String> initialParams = new ParamFileReader().execute();
    final ExecutionContext context = new ExecutionContext();
    context.putAll(initialParams);

    final List<CurlEntry> curlEntries = new CurlFileReader().execute();

    final CurlVariableResolver curlVariableResolver = new CurlVariableResolver();
    final CurlPreparer curlPreparer = new CurlPreparer();
    final JsonFileSaver jsonFileSaver = new JsonFileSaver();
    final ResponseVariableExtractor responseVariableExtractor = new ResponseVariableExtractor();

    for (final CurlEntry entry : curlEntries) {
      final CurlEntry resolvedEntry = curlVariableResolver.execute(entry, context);
      final String response = curlPreparer.execute(resolvedEntry);
      jsonFileSaver.execute(resolvedEntry.fileName(), response);
      final Map<String, String> newVars = responseVariableExtractor.execute(response);
      context.putAll(newVars);
    }
  }
}
