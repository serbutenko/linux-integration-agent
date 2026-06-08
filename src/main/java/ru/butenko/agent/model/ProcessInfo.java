package ru.butenko.agent.model;

public record ProcessInfo(
        long pid,
        String command,
        String user,
        boolean alive
) {
}
