package com.project.savecurlresult.gateway;

import static java.util.Objects.isNull;

import com.project.savecurlresult.domain.RequestEntry;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.springframework.stereotype.Component;

@Component
public class CurlExecutorImpl implements CurlExecutor {
  private final HttpClient httpClient = HttpClient.newHttpClient();

  public String execute(final RequestEntry requestEntry) {
    final String url = requestEntry.getUrl();
    final HttpRequest.BodyPublisher body =
        isNull(requestEntry.getBody())
            ? HttpRequest.BodyPublishers.noBody()
            : requestEntry.getBody();

    final HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(url))
            .method(requestEntry.getMethod(), body)
            .build();

    HttpResponse<String> response;
    try {
      response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    } catch (IOException | InterruptedException e) {
      System.out.printf("Error sending request to %s\n", url);
      throw new RuntimeException(e);
    }

    return response.body();
  }
}
