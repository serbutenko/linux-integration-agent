package ru.butenko.agent.service;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import ru.butenko.agent.model.HttpCheckRequest;
import ru.butenko.agent.model.HttpCheckResult;

import java.net.InetSocketAddress;

import static org.assertj.core.api.Assertions.assertThat;

class HttpCheckServiceTest {
    @Test
    void check_shouldReturnSuccessForTwoHundredResponse() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        server.createContext("/health", exchange -> {
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
        });
        server.start();

        try {
            HttpCheckService service = new HttpCheckService(1000);
            String url = "http://localhost:%d/health".formatted(server.getAddress().getPort());
            HttpCheckResult result = service.check(new HttpCheckRequest(url));

            assertThat(result.success()).isTrue();
            assertThat(result.statusCode()).isEqualTo(200);
        } finally {
            server.stop(0);
        }
    }
}
