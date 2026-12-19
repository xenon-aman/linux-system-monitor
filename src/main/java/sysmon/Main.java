package sysmon;

import oshi.SystemInfo;
import oshi.software.os.OperatingSystem;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        SystemInfo si = new SystemInfo();
        OperatingSystem os = si.getOperatingSystem();

        CpuMonitor cpu = new CpuMonitor(si.getHardware().getProcessor());
        MemoryMonitor memory = new MemoryMonitor(si.getHardware().getMemory());
        DiskMonitor disk = new DiskMonitor(os.getFileSystem());
        ProcessMonitor processes = new ProcessMonitor(os);
        AlertManager alerts = new AlertManager();

        while (true) {
            Thread.sleep(2000);
            System.out.println("\n========== SYSTEM MONITOR ==========");
            System.out.println("Uptime : " + formatUptime(os.getSystemUptime()));
            cpu.show(alerts);
            memory.show(alerts);
            disk.show(alerts);
            processes.show();
        }
    }

    static String formatUptime(long seconds) {
        long days = seconds / 86400;
        long hours = (seconds % 86400) / 3600;
        long mins = (seconds % 3600) / 60;
        return days + "d " + hours + "h " + mins + "m";
    }
}