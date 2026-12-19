# Linux System Monitoring Tool

A Java terminal application that monitors system resources in real time.

## Features
- CPU utilization
- RAM and swap utilization
- Disk usage
- Running processes (top 5 by memory)
- System uptime
- Threshold warnings, saved to alerts.log

## Technologies
Java 17, Maven, OSHI library

## How to run
mvn compile exec:java -Dexec.mainClass=sysmon.Main