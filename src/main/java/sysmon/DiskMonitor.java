package sysmon;

import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;

import java.util.HashSet;
import java.util.Set;

public class DiskMonitor {
    static final double LIMIT = 90;

    private final FileSystem fs;

    public DiskMonitor(FileSystem fs) {
        this.fs = fs;
    }

    public void show(AlertManager alerts) {
        Set<String> seen = new HashSet<>();   // remembers disks already shown
        for (OSFileStore disk : fs.getFileStores()) {
            long total = disk.getTotalSpace();
            if (total == 0) continue;
            long usable = disk.getUsableSpace();

            // Same size and free space = same disk mounted more than once. Skip it.
            if (!seen.add(total + "-" + usable)) continue;

            long used = total - usable;
            double percent = used * 100.0 / total;
            System.out.printf("Disk   : %s  %d GB / %d GB (%.1f%%)%n",
                    disk.getMount(), used / 1073741824L,
                    total / 1073741824L, percent);
            alerts.check("Disk " + disk.getMount(), percent, LIMIT);
        }
    }
}