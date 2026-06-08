package ru.butenko.agent.model;

public record SystemInfo(
        String osName,
        String osVersion,
        String osArch,
        String javaVersion,
        int availableProcessors,
        long totalMemoryBytes,
        long freeMemoryBytes,
        long uptimeMillis
) {
}
