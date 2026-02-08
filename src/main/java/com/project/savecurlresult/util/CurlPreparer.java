package com.project.savecurlresult.util;

import static java.util.Objects.isNull;

import com.project.savecurlresult.domain.CurlEntry;
import com.project.savecurlresult.domain.RequestEntry;
import com.project.savecurlresult.gateway.CurlExecutorImpl;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class CurlPreparer {
  public static final String METHOD_GET = "GET";
  public static final String METHOD_POST = "POST";
  public static final String METHOD_PATCH = "PATCH";
  public static final String METHOD_DELETE = "DELETE";
  public static final String REGEX_SEPARATED_BY_SPACE = "\\s+";
  public static final String HTTP = "http";
  public static final List<String> HTTP_METHODS = List.of(METHOD_GET, METHOD_POST, METHOD_PATCH, METHOD_DELETE);
  public static final String ERROR_URL_NOT_FOUND = "URL NOT FOUND: ";

  public String execute(final CurlEntry entry) {
    final String curl = entry.curlCommand();

    String method = METHOD_GET;
    String url = null;

    final String[] partsFromCurl = curl.split(REGEX_SEPARATED_BY_SPACE);
    for (final String part : partsFromCurl) {
      if (HTTP_METHODS.contains(part)) {
        method = part;
      }
      if (part.startsWith(HTTP)) {
        url = part;
      }
    }

    if (isNull(url)) {
      throw new IllegalArgumentException(ERROR_URL_NOT_FOUND + curl);
    }

    final RequestEntry requestEntry = new RequestEntry(method, url, null);
    return new CurlExecutorImpl().execute(requestEntry);
  }
}
