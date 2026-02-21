package com.multithreading.manager;

import com.multithreading.tasks.FileProcessorTask;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class FileProcessingManager {

    private final ExecutorService threadPool;
    private final List<Future<Map<String, Object>>> futures = new CopyOnWriteArrayList<>();
    private final AtomicInteger processedFiles = new AtomicInteger(0);
    private final AtomicInteger failedFiles = new AtomicInteger(0);

    public FileProcessingManager(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void processDirectory(String directoryPath) throws IOException, InterruptedException {

        List<Path> files = new ArrayList<>();

        try (Stream<Path> paths = Files.walk(Paths.get(directoryPath))) {
            paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".txt")
                            || path.toString().endsWith(".csv")
                            || path.toString().endsWith(".log"))
                    .forEach(files::add);
        }

        System.out.println("Found " + files.size() + " files.");

        for (Path file : files) {
            FileProcessorTask task = new FileProcessorTask(file, processedFiles);
            futures.add(threadPool.submit(task));
        }

        monitorProgress();
        collectResults();
    }

    private void monitorProgress() throws InterruptedException {
        while (!allTasksCompleted()) {
            System.out.println("Processed: " + processedFiles.get());
            Thread.sleep(1000);
        }
    }

    private boolean allTasksCompleted() {
        for (Future<?> f : futures) {
            if (!f.isDone()) return false;
        }
        return true;
    }

    private void collectResults() {
        for (Future<Map<String, Object>> future : futures) {
            try {
                Map<String, Object> result = future.get();
                if ("ERROR".equals(result.get("status"))) {
                    failedFiles.incrementAndGet();
                }
            } catch (Exception e) {
                failedFiles.incrementAndGet();
            }
        }

        System.out.println("Processing Complete.");
        System.out.println("Success: " + processedFiles.get());
        System.out.println("Failed: " + failedFiles.get());
    }

    public void shutdown() {
        threadPool.shutdown();
    }
}