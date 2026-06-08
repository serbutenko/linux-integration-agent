package ru.butenko.agent.service;

import org.springframework.stereotype.Component;
import ru.butenko.agent.model.PortInfo;

import java.time.Duration;
import java.util.List;

@Component
public class PortScanner {
    private final SafeCommandExecutor commandExecutor;
    private final PortParser portParser;

    public PortScanner(SafeCommandExecutor commandExecutor, PortParser portParser) {
        this.commandExecutor = commandExecutor;
        this.portParser = portParser;
    }

    public List<PortInfo> scan(Duration timeout) {
        CommandResult ssResult = commandExecutor.execute(List.of("ss", "-tulpen"), timeout);
        if (ssResult.success()) {
            return portParser.parseSs(ssResult.output());
        }

        CommandResult netstatResult = commandExecutor.execute(List.of("netstat", "-tulpen"), timeout);
        if (netstatResult.success()) {
            return portParser.parseNetstat(netstatResult.output());
        }

        return List.of();
    }
}
