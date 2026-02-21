package com.multithreading.benchmark;

import com.multithreading.manager.FileProcessingManager;

public class PerformanceBenchmark {

    public void runBenchmark(String directoryPath) throws Exception {

        int[] threadCounts = {1, 2, 4, 8};

        for (int threads : threadCounts) {

            long start = System.currentTimeMillis();

            FileProcessingManager manager = new FileProcessingManager(threads);
            manager.processDirectory(directoryPath);
            manager.shutdown();

            long end = System.currentTimeMillis();

            System.out.println("Threads: " + threads + 
                    " | Time: " + (end - start) + " ms");
        }
    }
}