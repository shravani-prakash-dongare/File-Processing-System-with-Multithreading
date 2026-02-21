package com.multithreading.queue;

import java.nio.file.Path;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConcurrentFileQueue {

    private final BlockingQueue<Path> queue;

    public ConcurrentFileQueue(int capacity) {
        this.queue = new LinkedBlockingQueue<>(capacity);
    }

    public void addFile(Path file) throws InterruptedException {
        queue.put(file);
    }

    public Path getFile() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }
}