package ru.butenko.agent.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.butenko.agent.model.PortInfo;
import ru.butenko.agent.model.ProcessInfo;
import ru.butenko.agent.model.SystemInfo;
import ru.butenko.agent.service.SystemService;

import java.util.List;

@RestController
@RequestMapping("/api/system")
public class SystemController {
    private final SystemService systemService;

    public SystemController(SystemService systemService) {
        this.systemService = systemService;
    }

    @GetMapping("/info")
    public SystemInfo info() {
        return systemService.info();
    }

    @GetMapping("/processes")
    public List<ProcessInfo> processes() {
        return systemService.processes();
    }

    @GetMapping("/ports")
    public List<PortInfo> ports() {
        return systemService.ports();
    }
}
