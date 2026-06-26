# Multithreaded CPU Scheduling Simulator

Java coursework project for CSC 227 Operating Systems.

The simulator models a simplified operating system scheduling workflow using three concurrent components:

- Job Loader thread: reads processes from `job.txt` and creates PCB objects.
- Memory Admission thread: moves jobs into the ready queue when enough memory is available.
- Main Scheduler thread: runs the selected scheduling algorithm.

## Scheduling algorithms

The program supports:

1. Shortest Job First (SJF)
2. Round Robin (RR) with time quantum = 5 ms
3. Priority Scheduling (Non-Preemptive) with starvation detection / aging

## My contribution

- Implemented the Round Robin scheduling algorithm.
- Implemented output formatting, including the Gantt chart, results table, and performance metrics.
- Contributed to output integration in `Main.java`.
- Wrote the report section comparing Gantt charts and tables.

## Project structure

```text
.
├── job.txt
├── report/
│   └── Report.pdf
└── src/
    └── csc227_project/
        ├── Main.java
        ├── OutputPrinter.java
        ├── PCB.java
        ├── PriorityScheduler.java
        ├── RRScheduler.java
        ├── SharedQueues.java
        ├── SJFScheduler.java
        ├── Thread1.java
        └── Thread2.java
```

## Input format

Each line in `job.txt` follows this format:

```text
ProcessID:BurstTime:Priority;MemoryRequired
```

Example:

```text
1:18:5;200
2:7:2;300
```

## How to compile and run

Run these commands from the project root folder:

```bash
javac -d out src/csc227_project/*.java
java -cp out csc227_project.Main
```

Then choose one of the menu options:

```text
1. Shortest Job First (SJF)
2. Round Robin (RR)
3. Priority (Non-Preemptive)
4. Exit
```

## Notes

This project was developed as part of the CSC 227 Operating Systems coursework.
