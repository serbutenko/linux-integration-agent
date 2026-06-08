package ru.butenko.agent.service;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
public class SafeCommandExecutor {
    private static final Set<String> ALLOWED_COMMANDS = Set.of("ss", "netstat");

    public CommandResult execute(List<String> command, Duration timeout) {
        if (command.isEmpty() || !ALLOWED_COMMANDS.contains(command.getFirst())) {
            return new CommandResult(false, "", "Command is not allowed");
        }

        try {
            Process process = new ProcessBuilder(command).redirectErrorStream(true).start();
            boolean finished = process.waitFor(timeout.toMillis(), TimeUnit.MILLISECONDS);
            if (!finished) {
                process.destroyForcibly();
                return new CommandResult(false, "", "Command timed out");
            }

            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            return new CommandResult(process.exitValue() == 0, output, process.exitValue() == 0 ? "" : output);
        } catch (IOException ex) {
            return new CommandResult(false, "", ex.getMessage());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return new CommandResult(false, "", "Command interrupted");
        }
    }
}
