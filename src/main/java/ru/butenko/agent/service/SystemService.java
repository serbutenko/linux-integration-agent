package ru.butenko.agent.service;

import org.springframework.stereotype.Service;
import ru.butenko.agent.model.PortInfo;
import ru.butenko.agent.model.ProcessInfo;
import ru.butenko.agent.model.SystemInfo;

import java.lang.management.ManagementFactory;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;

@Service
public class SystemService {
    private final PortScanner portScanner;

    public SystemService(PortScanner portScanner) {
        this.portScanner = portScanner;
    }

    public SystemInfo info() {
        Runtime runtime = Runtime.getRuntime();
        return new SystemInfo(
                System.getProperty("os.name"),
                System.getProperty("os.version"),
                System.getProperty("os.arch"),
                System.getProperty("java.version"),
                runtime.availableProcessors(),
                runtime.totalMemory(),
                runtime.freeMemory(),
                ManagementFactory.getRuntimeMXBean().getUptime()
        );
    }

    public List<ProcessInfo> processes() {
        return ProcessHandle.allProcesses()
                .sorted(Comparator.comparingLong(ProcessHandle::pid))
                .limit(200)
                .map(this::toProcessInfo)
                .toList();
    }

    public List<PortInfo> ports() {
        return portScanner.scan(Duration.ofMillis(2000));
    }

    private ProcessInfo toProcessInfo(ProcessHandle handle) {
        ProcessHandle.Info info = handle.info();
        return new ProcessInfo(
                handle.pid(),
                info.command().orElse("unknown"),
                info.user().orElse("unknown"),
                handle.isAlive()
        );
    }
}
