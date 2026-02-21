package com.multithreading;

import com.multithreading.manager.FileProcessingManager;
import com.multithreading.patterns.ProducerConsumerExample;
import com.multithreading.monitor.ThreadMonitor;
import com.multithreading.benchmark.PerformanceBenchmark;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== MULTITHREADED FILE PROCESSING SYSTEM ===");
            System.out.println("1. Process Directory (Thread Pool)");
            System.out.println("2. Producer-Consumer Example");
            System.out.println("3. Thread Monitoring");
            System.out.println("4. Performance Benchmark");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter directory path: ");
                        String path = scanner.nextLine();

                        System.out.print("Enter thread pool size (recommended 4-8): ");
                        int size = scanner.nextInt();

                        FileProcessingManager manager = new FileProcessingManager(size);
                        manager.processDirectory(path);
                        manager.shutdown();
                        break;

                    case 2:
                        ProducerConsumerExample example = new ProducerConsumerExample();
                        example.start();
                        break;

                    case 3:
                        ThreadMonitor monitor = new ThreadMonitor();
                        monitor.printThreadStats();
                        break;

                    case 4:
                        System.out.print("Enter directory path for benchmark: ");
                        String benchmarkPath = scanner.nextLine();

                        PerformanceBenchmark benchmark = new PerformanceBenchmark();
                        benchmark.runBenchmark(benchmarkPath);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}