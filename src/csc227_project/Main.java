package csc227_project;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SharedQueues shared = null;
        Thread1 t1 = null;
        Thread2 t2 = null;

        try {
           
            System.out.println();
            System.out.println("==========================================");
            System.out.println("    CPU Scheduling Simulator - CSC 227   ");
            System.out.println("==========================================");
            System.out.println("  1. Shortest Job First (SJF)");
            System.out.println("  2. Round Robin (RR)");
            System.out.println("  3. Priority (Non-Preemptive)");
            System.out.println("  4. Exit");
            System.out.println("==========================================");

            int choice = readChoice(sc);

            if (choice == 4) {
                System.out.println("Goodbye!");
                return;
            }

            String filename = "job.txt";
            File jobFile = new File(filename);
            if (!jobFile.exists()) {
                System.out.println("Error: job.txt not found. Please place job.txt in the project root folder.");
                return;
            }

            shared = new SharedQueues();
            t1 = new Thread1(shared, filename);
            t2 = new Thread2(shared);

            t1.start();
            t2.start();

            
            Thread.sleep(50);

            List<PCB> results = new ArrayList<>();
            List<int[]> gantt = new ArrayList<>();

            switch (choice) {
                case 1:
                    SJFScheduler.run(shared, results, gantt);
                    break;
                case 2:
                    RRScheduler.run(shared, results, gantt);
                    break;
                case 3:
                    PriorityScheduler.run(shared, results, gantt);
                    break;
                default:
                    
                    System.out.println("Invalid scheduling choice.");
                    return;
            }

            t1.join();
            t2.join();

            if (results.isEmpty()) {
                System.out.println("No processes were executed. Please check job.txt.");
                return;
            }

            OutputPrinter.printGantt(gantt);
            OutputPrinter.printTable(results);
            OutputPrinter.printMetrics(results, choice == 3);

        } catch (InterruptedException e) {
           
            Thread.currentThread().interrupt();
            System.out.println("Simulation was interrupted.");

        } catch (Exception e) {
            
            System.out.println("An unexpected error occurred: " + e.getMessage());

        } finally {
            if (shared != null) {
               
                shared.setSchedulerDone();
            }
            sc.close();
        }
    }

  
    private static int readChoice(Scanner sc) {
        int choice;

        while (true) {
            System.out.print("Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());

                if (choice >= 1 && choice <= 4) {
                    return choice;
                }

                System.out.println("Please enter 1, 2, 3, or 4.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (1-4).");
            }
        }
    }
}
