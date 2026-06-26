package csc227_project;

import java.util.List;


public class RRScheduler {

    private static final int QUANTUM = 5;

    public static void run(SharedQueues shared, List<PCB> results, List<int[]> gantt) {
        int time = 0;
        shared.setCurrentTime(time);

        while (true) {

          
            if (shared.isReadyQueueEmpty() && shared.isThread1Done() && shared.isJobQueueEmpty()) {
                break;
            }

      
            if (shared.isReadyQueueEmpty()) {
                Thread.yield();
                continue;
            }

         
            while (shared.canLoadNextJob()) {
                Thread.yield();
            }

            PCB current = shared.pollReadyQueue();
            if (current == null) {
                continue;
            }

            current.state = "running";

      
            if (current.startTime == -1) {
                current.startTime = time;
            }

            int start = time;
            int startBurst = current.remainingBurst;
            int runTime = Math.min(QUANTUM, current.remainingBurst);
            current.remainingBurst -= runTime;
            time += runTime;
            shared.setCurrentTime(time);
            int end = time;

            
            gantt.add(new int[]{current.processID, start, end, startBurst, current.remainingBurst});

            if (current.remainingBurst == 0) {
                current.state = "terminated";
                current.terminationTime = time;
                current.turnaroundTime = current.terminationTime; 
                current.waitingTime = current.turnaroundTime - current.burstTime;
                results.add(current);
                shared.freeMemory(current.memoryRequired);
            } else {
                current.state = "ready";
                shared.addToReadyQueue(current);
            }
        }
        shared.setSchedulerDone();
    }
}
