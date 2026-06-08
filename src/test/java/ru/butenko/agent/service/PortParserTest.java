package ru.butenko.agent.service;

import org.junit.jupiter.api.Test;
import ru.butenko.agent.model.PortInfo;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class PortParserTest {
    private final PortParser parser = new PortParser();

    @Test
    void parseSs_shouldReadListeningPorts() {
        String output = """
                Netid State  Recv-Q Send-Q Local Address:Port Peer Address:PortProcess
                tcp   LISTEN 0      4096   0.0.0.0:8080       0.0.0.0:*    users:(("java",pid=12,fd=7))
                udp   UNCONN 0      0      127.0.0.1:5353     0.0.0.0:*
                """;

        List<PortInfo> ports = parser.parseSs(output);

        assertThat(ports).hasSize(2);
        assertThat(ports.getFirst().protocol()).isEqualTo("tcp");
        assertThat(ports.getFirst().localAddress()).isEqualTo("0.0.0.0");
        assertThat(ports.getFirst().port()).isEqualTo(8080);
    }

    @Test
    void parseNetstat_shouldReadProcessColumn() {
        String output = """
                Proto Recv-Q Send-Q Local Address Foreign Address State PID/Program name
                tcp   0      0      0.0.0.0:5432  0.0.0.0:*       LISTEN 120/postgres
                """;

        List<PortInfo> ports = parser.parseNetstat(output);

        assertThat(ports).hasSize(1);
        assertThat(ports.getFirst().process()).isEqualTo("120/postgres");
    }
}
