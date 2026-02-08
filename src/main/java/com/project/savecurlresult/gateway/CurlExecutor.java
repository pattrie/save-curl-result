package com.project.savecurlresult.gateway;

import com.project.savecurlresult.domain.RequestEntry;

public interface CurlExecutor {
  String execute(final RequestEntry requestEntry);
}
