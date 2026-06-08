package ru.butenko.agent.model;

public record HttpCheckResult(
        String url,
        boolean success,
        int statusCode,
        long latencyMillis,
        String error
) {
}
