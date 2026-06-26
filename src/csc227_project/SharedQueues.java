package csc227_project;

import java.util.LinkedList;
import java.util.Queue;


public class SharedQueues {

	static final int TOTAL_MEMORY = 2048;
	private boolean available = true;

	private final Queue<PCB> jobQueue    = new LinkedList<>();
	private final Queue<PCB> readyQueue  = new LinkedList<>();
	private int availableMemory          = TOTAL_MEMORY;
	private boolean thread1Done          = false;
	private boolean schedulerDone        = false;
	private int currentTime              = 0;

	private synchronized void acquire() {
		while (!available)
			;
		available = false; 
	}

	private synchronized void release() {
		available = true; 
	}

	public void setCurrentTime(int t) {
		acquire();
		currentTime = t;
		release();
	}

	public int getCurrentTime() {
		acquire();
		int t = currentTime;
		release();
		return t;
	}

	public void addToJobQueue(PCB p) {
		acquire();          
		jobQueue.add(p);    
		release();        
	}

	public PCB peekJobQueue() {
		acquire();
		PCB p = jobQueue.peek();
		release();
		return p;
	}

	public PCB pollJobQueue() {
		acquire();
		PCB p = jobQueue.poll();
		release();
		return p;
	}

	public boolean isJobQueueEmpty() {
		acquire();
		boolean empty = jobQueue.isEmpty();
		release();
		return empty;
	}

	public void addToReadyQueue(PCB p) {
		acquire();
		p.state = "ready";
		p.readyQueueEntryTime = currentTime;
		readyQueue.add(p);
		release();
	}

	public void requeueReadyProcess(PCB p) {
		acquire();
		p.state = "ready";
		readyQueue.add(p);
		release();
	}

	public PCB pollReadyQueue() {
		acquire();
		PCB p = readyQueue.poll();
		release();
		return p;
	}

	public boolean isReadyQueueEmpty() {
		acquire();
		boolean empty = readyQueue.isEmpty();
		release();
		return empty;
	}

	public int readyQueueSize() {
		acquire();
		int size = readyQueue.size();
		release();
		return size;
	}

	public PCB[] readyQueueCopy() {
		acquire();
		PCB[] copy = readyQueue.toArray(new PCB[0]);
		release();
		return copy;
	}

	public int getAvailableMemory() {
		acquire();
		int mem = availableMemory;
		release();
		return mem;
	}

	public void allocateMemory(int amount) {
		acquire();
		availableMemory -= amount;
		release();
	}

	public void freeMemory(int amount) {
		acquire();
		availableMemory += amount;
		release();
	}

	public boolean canLoadNextJob() {
		acquire();
		PCB next = jobQueue.peek();
		boolean can = next != null && availableMemory >= next.memoryRequired;
		release();
		return can;
	}

	public void setThread1Done() {
		acquire();
		thread1Done = true;
		release();
	}

	public boolean isThread1Done() {
		acquire();
		boolean done = thread1Done;
		release();
		return done;
	}

	public void setSchedulerDone() {
		acquire();
		schedulerDone = true;
		release();
	}

	public boolean isSchedulerDone() {
		acquire();
		boolean done = schedulerDone;
		release();
		return done;
	}
}