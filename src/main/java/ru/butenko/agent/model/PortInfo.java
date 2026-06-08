package ru.butenko.agent.model;

public record PortInfo(
        String protocol,
        String localAddress,
        int port,
        String process
) {
}
