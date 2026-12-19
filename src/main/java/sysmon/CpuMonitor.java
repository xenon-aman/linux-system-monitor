package sysmon;

import oshi.hardware.CentralProcessor;

public class CpuMonitor {
    static final double LIMIT = 80;

    private final CentralProcessor cpu;
    private long[] prevTicks;

    public CpuMonitor(CentralProcessor cpu) {
        this.cpu = cpu;
        this.prevTicks = cpu.getSystemCpuLoadTicks();
    }

    public void show(AlertManager alerts) {
        double usage = cpu.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        prevTicks = cpu.getSystemCpuLoadTicks();
        System.out.printf("CPU    : %.1f%%%n", usage);
        alerts.check("CPU usage", usage, LIMIT);
    }
}