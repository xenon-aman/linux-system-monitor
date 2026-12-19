package sysmon;

import oshi.software.os.OSProcess;
import oshi.software.os.OperatingSystem;
import java.util.List;

public class ProcessMonitor {
    private final OperatingSystem os;

    public ProcessMonitor(OperatingSystem os) {
        this.os = os;
    }

    public void show() {
        System.out.println("Total processes: " + os.getProcessCount());
        System.out.println("Top 5 processes by memory:");
        System.out.printf("  %-8s %-25s %s%n", "PID", "NAME", "MEMORY(MB)");
        List<OSProcess> top = os.getProcesses(null,
                OperatingSystem.ProcessSorting.RSS_DESC, 5);
        for (OSProcess p : top) {
            System.out.printf("  %-8d %-25s %d%n", p.getProcessID(),
                    p.getName(), p.getResidentSetSize() / 1048576);
        }
    }
}