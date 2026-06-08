package ru.butenko.agent.service;

import org.springframework.stereotype.Component;
import ru.butenko.agent.model.PortInfo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class PortParser {
    public List<PortInfo> parseSs(String output) {
        return output.lines()
                .filter(line -> line.startsWith("tcp") || line.startsWith("udp"))
                .map(this::parseSsLine)
                .flatMap(Optional::stream)
                .toList();
    }

    public List<PortInfo> parseNetstat(String output) {
        return output.lines()
                .filter(line -> line.startsWith("tcp") || line.startsWith("udp"))
                .map(this::parseNetstatLine)
                .flatMap(Optional::stream)
                .toList();
    }

    private Optional<PortInfo> parseSsLine(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length < 5) {
            return Optional.empty();
        }

        String protocol = parts[0];
        String localAddress = parts[4];
        return parseAddress(localAddress)
                .map(address -> new PortInfo(protocol, address.host(), address.port(), extractProcess(line)));
    }

    private Optional<PortInfo> parseNetstatLine(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length < 4) {
            return Optional.empty();
        }

        String protocol = parts[0];
        String localAddress = parts[3];
        String process = parts.length >= 7 ? parts[6] : "unknown";
        return parseAddress(localAddress)
                .map(address -> new PortInfo(protocol, address.host(), address.port(), process));
    }

    private Optional<Address> parseAddress(String value) {
        int separator = value.lastIndexOf(':');
        if (separator < 0 || separator == value.length() - 1) {
            return Optional.empty();
        }

        String portValue = value.substring(separator + 1);
        if (!portValue.chars().allMatch(Character::isDigit)) {
            return Optional.empty();
        }

        String host = value.substring(0, separator);
        if (host.isBlank()) {
            host = "*";
        }

        return Optional.of(new Address(host, Integer.parseInt(portValue)));
    }

    private String extractProcess(String line) {
        return Arrays.stream(line.split("\\s+"))
                .filter(part -> part.startsWith("users:"))
                .findFirst()
                .orElse("unknown");
    }

    private record Address(String host, int port) {
    }
}
