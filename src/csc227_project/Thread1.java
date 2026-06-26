package csc227_project;

import java.io.*;




public class Thread1 extends Thread {

	private final SharedQueues shared;	
	private final String filename;	



	public Thread1(SharedQueues shared, String filename) {
		this.shared   = shared;
		this.filename = filename;
	}


	public void run() {

		int order = 0; 


		try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
			String line;

		
			while ((line = br.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty()) continue; 

			
				String[] parts = line.split("[:;]"); 
				int id       = Integer.parseInt(parts[0].trim());
				int burst    = Integer.parseInt(parts[1].trim());
				int priority = Integer.parseInt(parts[2].trim());
				int memory   = Integer.parseInt(parts[3].trim());

				
				PCB pcb = new PCB(id, burst, priority, memory, order++);

		
				shared.addToJobQueue(pcb);
			}

		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
		
		shared.setThread1Done();
	}
}