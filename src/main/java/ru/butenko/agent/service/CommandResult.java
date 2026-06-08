package ru.butenko.agent.service;

public record CommandResult(
        boolean success,
        String output,
        String error
) {
}
