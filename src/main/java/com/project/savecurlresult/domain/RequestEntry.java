package com.project.savecurlresult.domain;

import lombok.Getter;

import java.net.http.HttpRequest;

@Getter
public class RequestEntry {
    private final String method;
    private final String url;
    private final HttpRequest.BodyPublisher body;

    public RequestEntry(String method, String url, HttpRequest.BodyPublisher body) {
        this.method = method;
        this.url = url;
        this.body = body;
    }
}
