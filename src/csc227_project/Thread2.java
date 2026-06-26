package csc227_project;


//Thread2 is a thread that loads jobs from the job queue to the ready queue.
public class Thread2 extends Thread {

	private final SharedQueues shared;

	public Thread2(SharedQueues shared) {
		this.shared = shared;
	}

	@Override
	public void run() {

		while (true) {


			if (shared.isThread1Done() && shared.isJobQueueEmpty()
					&& shared.isReadyQueueEmpty() && shared.isSchedulerDone()) {
				break;
			}

			PCB next = shared.peekJobQueue();

			if (next == null) {

				sleepBriefly();
				continue;
			}


			if (next.memoryRequired > SharedQueues.TOTAL_MEMORY) {
				shared.pollJobQueue();
				next.state = "rejected";
				System.out.println("Warning: P" + next.processID
						+ " requires " + next.memoryRequired + " MB, which exceeds the total memory limit ("
						+ SharedQueues.TOTAL_MEMORY + " MB). Process skipped.");
				continue;
			}

			if (shared.getAvailableMemory() >= next.memoryRequired) {
				shared.pollJobQueue();
				shared.allocateMemory(next.memoryRequired);
				shared.addToReadyQueue(next); 
			} else {

				sleepBriefly();
			}
		}
	}

	private void sleepBriefly() {
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
