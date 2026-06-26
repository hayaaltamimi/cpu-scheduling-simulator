package csc227_project;
import java.util.List;
import java.util.ArrayList;


public class SJFScheduler {

   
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

            
            PCB[] queue = shared.readyQueueCopy(); 
            PCB chosen = queue[0]; 

            for (PCB p : queue) {
                if (p.burstTime < chosen.burstTime) { 
                    chosen = p;
                } else if (p.burstTime == chosen.burstTime && p.arrivalOrder < chosen.arrivalOrder) {
                    chosen = p;
                }
            }

            chosen = removeById(shared, chosen.processID);
            if (chosen == null) continue; 

            chosen.state= "running";
            chosen.startTime = time; 
            int startBurst = chosen.remainingBurst;
            time += chosen.burstTime;
            shared.setCurrentTime(time);
            gantt.add(new int[]{chosen.processID, chosen.startTime, time, startBurst, 0}); 
            chosen.state = "terminated";
            chosen.terminationTime = time;
            chosen.turnaroundTime = chosen.terminationTime;
            chosen.waitingTime = chosen.turnaroundTime - chosen.burstTime; 
            results.add(chosen);
            shared.freeMemory(chosen.memoryRequired);
        }
        shared.setSchedulerDone();
    }

    
    private static PCB removeById(SharedQueues shared, int id) {
        List<PCB> temp = new ArrayList<>(); 
        PCB found = null;

   
        while (!shared.isReadyQueueEmpty()) {
            PCB p = shared.pollReadyQueue();
            if (p == null) break;

            if (p.processID == id && found == null) {
                found = p; 
            } else {
                temp.add(p); 
            }
        }

      
        for (PCB p : temp) {
            shared.requeueReadyProcess(p);
        }

        return found;
    }
}