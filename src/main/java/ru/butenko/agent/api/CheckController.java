package ru.butenko.agent.api;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.butenko.agent.model.HttpCheckRequest;
import ru.butenko.agent.model.HttpCheckResult;
import ru.butenko.agent.service.HttpCheckService;

@RestController
@RequestMapping("/api/checks")
public class CheckController {
    private final HttpCheckService httpCheckService;

    public CheckController(HttpCheckService httpCheckService) {
        this.httpCheckService = httpCheckService;
    }

    @PostMapping("/http")
    public HttpCheckResult checkHttp(@Valid @RequestBody HttpCheckRequest request) {
        return httpCheckService.check(request);
    }
}
