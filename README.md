# Linux System Monitoring Tool

A lightweight Java terminal application that monitors a computer's resources in real time and warns when usage crosses a threshold. Runs on Windows and Linux.

## Features
- **CPU utilization** (live percentage)
- **RAM and swap utilization**
- **Disk usage** for every mounted disk
- **Running processes** (total count and top 5 by memory)
- **System uptime**
- **Threshold warnings** printed on screen and saved with a timestamp to `alerts.log`

## Screenshots

**Live monitoring output**

![Output](screenshots/output.png)

**Warning when a limit is crossed**

![Warning](screenshots/linux-warning.png)

## Technologies
- Java 17+
- Maven
- [OSHI](https://github.com/oshi/oshi) library (reads system information; on Linux it uses the `/proc` files)

## Project structure
```
src/main/java/sysmon/
  Main.java            - starts the program and runs the refresh loop
  CpuMonitor.java      - calculates CPU usage
  MemoryMonitor.java   - RAM and swap usage
  DiskMonitor.java     - disk usage per mount point
  ProcessMonitor.java  - process count and top processes
  AlertManager.java    - checks limits, prints warnings, writes the log
```

## How it works
- The program refreshes every 2 seconds.
- CPU usage is calculated by taking two readings of the CPU's busy/idle time and comparing them.
- RAM uses "available" memory instead of "free" memory, since Linux uses spare RAM as cache.
- Warning limits: CPU 80%, RAM 80%, Disk 90% (constants at the top of each class).

## How to run
Requirements: JDK 17 or newer and Maven.

```
git clone https://github.com/xenon-aman/linux-system-monitor.git
cd linux-system-monitor
mvn compile exec:java -Dexec.mainClass=sysmon.Main
```
Press `Ctrl + C` to stop.

## Future improvements
- Per-process CPU usage
- Email or Telegram alerts
- Configurable limits from a file
- Web dashboard to monitor several machines

**Running on Linux (Ubuntu, GitHub Codespaces)**



![Linux](screenshots/linux.png)
![Linux warning](screenshots/linux-warning.png)