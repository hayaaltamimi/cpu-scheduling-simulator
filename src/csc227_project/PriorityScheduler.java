package csc227_project;


import java.util.ArrayList;
import java.util.List;
 

public class PriorityScheduler {
 
    private static final int AGING_INTERVAL = 4; 
 
    public static void run(SharedQueues shared, List<PCB> results, List<int[]> gantt) {
        int time = 0;
        shared.setCurrentTime(time); 
 
        while (true) {
 
            if (shared.isReadyQueueEmpty() && shared.isThread1Done() && shared.isJobQueueEmpty())
                break;
 
            if (shared.isReadyQueueEmpty()) {
                Thread.yield();
                continue;
            }
 
            
            while (shared.canLoadNextJob()) {
                Thread.yield();
            }
 
            markStarvedProcesses(shared, time);
            PCB chosen = chooseHighestPriority(shared);
            chosen = removeById(shared, chosen.processID);
 
            if (chosen == null) continue;
 
            chosen.state = "running";
            if (chosen.startTime == -1)
                chosen.startTime = time;
 
            int start = time;
            int startBurst = chosen.remainingBurst;

          
            while (chosen.remainingBurst > 0) {
                chosen.remainingBurst--;
                time++;
                shared.setCurrentTime(time); 
                updateAging(shared);
                markStarvedProcesses(shared, time);
            }

            int end = time;
          
            gantt.add(new int[]{chosen.processID, start, end, startBurst, 0});
 
            chosen.state          = "terminated";
            chosen.terminationTime = time;
            chosen.turnaroundTime  = chosen.terminationTime; 
            chosen.waitingTime     = chosen.turnaroundTime - chosen.burstTime;
            results.add(chosen);
            shared.freeMemory(chosen.memoryRequired);
        }
        shared.setSchedulerDone();
    }
 
   
    private static PCB chooseHighestPriority(SharedQueues shared) {
        PCB[] queue = shared.readyQueueCopy();
        PCB best = queue[0];
 
        for (PCB p : queue) {
            if (p.priority < best.priority) {
                best = p;
            } else if (p.priority == best.priority && p.arrivalOrder < best.arrivalOrder) {
                best = p;
            }
        }
        return best;
    }
 
  
    private static void updateAging(SharedQueues shared) {
        PCB[] queue = shared.readyQueueCopy();
 
        for (PCB p : queue) {
            p.agingTimer++;
            if (p.agingTimer >= AGING_INTERVAL) {
                if (p.priority > 1)
                    p.priority--;
                p.agingTimer = 0;
            }
        }
    }
 
   
    private static void markStarvedProcesses(SharedQueues shared, int time) {
        int n = shared.readyQueueSize();
        if (n == 0) return;
 
        PCB[] queue = shared.readyQueueCopy();
        int starvationLimit = n * 5;
 
        for (PCB p : queue) {
            int waitingInReadyQueue = time - p.readyQueueEntryTime;
            if (waitingInReadyQueue > starvationLimit)
                p.starved = true;
        }
    }
 
 
    private static PCB removeById(SharedQueues shared, int id) {
        List<PCB> temp = new ArrayList<>();
        PCB found = null;
 
        while (!shared.isReadyQueueEmpty()) {
            PCB p = shared.pollReadyQueue();
            if (p == null) break;
 
            if (p.processID == id && found == null)
                found = p;
            else
                temp.add(p);
        }
 
        for (PCB p : temp)
            shared.requeueReadyProcess(p);
 
        return found;
    }
}