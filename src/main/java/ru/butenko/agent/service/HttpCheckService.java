package ru.butenko.agent.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.butenko.agent.model.HttpCheckRequest;
import ru.butenko.agent.model.HttpCheckResult;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class HttpCheckService {
    private final HttpClient httpClient;
    private final Duration timeout;

    public HttpCheckService(@Value("${agent.http-timeout-ms:3000}") long timeoutMillis) {
        this.timeout = Duration.ofMillis(timeoutMillis);
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();
    }

    public HttpCheckResult check(HttpCheckRequest request) {
        long startedAt = System.nanoTime();
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(request.url()))
                    .timeout(timeout)
                    .GET()
                    .build();

            HttpResponse<Void> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.discarding());
            long latency = latencyMillis(startedAt);
            boolean success = response.statusCode() >= 200 && response.statusCode() < 400;
            return new HttpCheckResult(request.url(), success, response.statusCode(), latency, "");
        } catch (IllegalArgumentException | IOException ex) {
            return new HttpCheckResult(request.url(), false, 0, latencyMillis(startedAt), ex.getMessage());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return new HttpCheckResult(request.url(), false, 0, latencyMillis(startedAt), "Request interrupted");
        }
    }

    private long latencyMillis(long startedAt) {
        return Duration.ofNanos(System.nanoTime() - startedAt).toMillis();
    }
}
