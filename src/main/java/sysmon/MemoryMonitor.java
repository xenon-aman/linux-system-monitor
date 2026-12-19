package sysmon;

import oshi.hardware.GlobalMemory;

public class MemoryMonitor {
    static final double LIMIT = 80;

    private final GlobalMemory mem;

    public MemoryMonitor(GlobalMemory mem) {
        this.mem = mem;
    }

    public void show(AlertManager alerts) {
        long total = mem.getTotal();
        long used = total - mem.getAvailable();
        double percent = used * 100.0 / total;
        System.out.printf("RAM    : %d MB / %d MB (%.1f%%)%n",
                used / 1048576, total / 1048576, percent);

        long swapTotal = mem.getVirtualMemory().getSwapTotal();
        long swapUsed = mem.getVirtualMemory().getSwapUsed();
        System.out.printf("Swap   : %d MB / %d MB%n",
                swapUsed / 1048576, swapTotal / 1048576);

        alerts.check("RAM usage", percent, LIMIT);
    }
}