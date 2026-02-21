package com.multithreading.patterns;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerExample {

    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>(10);

    class Producer implements Runnable {
        private final List<String> files;

        Producer(List<String> files) {
            this.files = files;
        }

        @Override
        public void run() {
            try {
                for (String file : files) {
                    queue.put(file);
                    System.out.println("Produced: " + file);
                    Thread.sleep(100);
                }
                queue.put("END");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    class Consumer implements Runnable {
        @Override
        public void run() {
            try {
                while (true) {
                    String file = queue.take();
                    if ("END".equals(file)) {
                        queue.put("END");
                        break;
                    }
                    System.out.println(Thread.currentThread().getName() + " processing " + file);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void start() throws InterruptedException {
        List<String> files = Arrays.asList("file1.txt", "file2.txt", "file3.txt");

        Thread producer = new Thread(new Producer(files));
        Thread consumer1 = new Thread(new Consumer());
        Thread consumer2 = new Thread(new Consumer());

        producer.start();
        consumer1.start();
        consumer2.start();

        producer.join();
        consumer1.join();
        consumer2.join();
    }
}