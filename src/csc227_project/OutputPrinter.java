package csc227_project;

import java.util.List;


public class OutputPrinter {

    public static void printGantt(List<int[]> gantt) {
        System.out.println("\nGantt Chart:");
        System.out.println("Process | Start | End | Burst Start | Burst End");
        System.out.println("--------------------------------------------------");

        for (int[] entry : gantt) {
            // entry: {pid, startTime, endTime, startBurst, endBurst}
            System.out.printf("P%-7d | %-5d | %-3d | %-11d | %-9d%n",
                    entry[0], entry[1], entry[2], entry[3], entry[4]);
        }
    }

    public static void printTable(List<PCB> results) {
        System.out.println("\nProcess Table:");
        System.out.println("PID | Burst | Start | Termination | Waiting | Turnaround");
        System.out.println("--------------------------------------------------------");

        for (PCB p : results) {
            System.out.printf("P%-2d | %-5d | %-5d | %-11d | %-7d | %-10d%n",
                    p.processID,
                    p.burstTime,
                    p.startTime,
                    p.terminationTime,
                    p.waitingTime,
                    p.turnaroundTime);
        }
    }

    public static void printMetrics(List<PCB> results, boolean showStarvation) {
        double totalWaiting = 0;
        double totalTurnaround = 0;

        for (PCB p : results) {
            totalWaiting += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
        }

        System.out.printf("%nAverage Waiting Time: %.2f ms%n", totalWaiting / results.size());
        System.out.printf("Average Turnaround Time: %.2f ms%n", totalTurnaround / results.size());

        if (showStarvation) {
            printStarvedProcesses(results);
        }
    }

    private static void printStarvedProcesses(List<PCB> results) {
        boolean found = false;

        System.out.print("Starved Processes: ");
        for (PCB p : results) {
            if (p.starved) {
                System.out.print("P" + p.processID + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("None");
        }
        System.out.println();
    }
}
