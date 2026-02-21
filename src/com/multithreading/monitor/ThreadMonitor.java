package com.multithreading.monitor;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

public class ThreadMonitor {

    private final ThreadMXBean threadMXBean;

    public ThreadMonitor() {
        this.threadMXBean = ManagementFactory.getThreadMXBean();
    }

    public void printThreadStats() {

        long[] threadIds = threadMXBean.getAllThreadIds();
        ThreadInfo[] infos = threadMXBean.getThreadInfo(threadIds);

        System.out.println("=== THREAD MONITOR ===");

        for (ThreadInfo info : infos) {
            if (info != null) {
                System.out.println("Thread: " + info.getThreadName());
                System.out.println("State: " + info.getThreadState());
                System.out.println("CPU Time: " + threadMXBean.getThreadCpuTime(info.getThreadId()));
                System.out.println("---------------------------");
            }
        }
    }
}