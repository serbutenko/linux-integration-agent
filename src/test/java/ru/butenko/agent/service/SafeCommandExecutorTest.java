package ru.butenko.agent.service;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SafeCommandExecutorTest {
    private final SafeCommandExecutor executor = new SafeCommandExecutor();

    @Test
    void execute_shouldRejectUnknownCommand() {
        CommandResult result = executor.execute(List.of("cat", "/etc/passwd"), Duration.ofSeconds(1));

        assertThat(result.success()).isFalse();
        assertThat(result.error()).isEqualTo("Command is not allowed");
    }
}
