package csc227_project;

public class PCB {

	int processID;
	String state; 
	int burstTime; 
	int remainingBurst; 
	int priority; 
	int memoryRequired; 
	int waitingTime; 
	int turnaroundTime; 
	int arrivalOrder; 
	int startTime; 
	int terminationTime; 
	
	int readyQueueEntryTime;
	int agingTimer;
	boolean starved; 

	
	public PCB(int processID, int burstTime, int priority, int memoryRequired, int arrivalOrder) {
		this.processID       = processID;
		this.burstTime       = burstTime;
		this.remainingBurst  = burstTime;
		this.priority        = priority;
		this.memoryRequired  = memoryRequired;
		this.arrivalOrder    = arrivalOrder;
		this.state           = "new";    
		this.startTime       = -1; 
		this.terminationTime = -1; 
		this.readyQueueEntryTime = 0;
		this.agingTimer = 0;
		this.starved = false;
		}
}