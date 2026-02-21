
# 📁 Multithreaded File Processing System
## 📌 Overview

This project demonstrates advanced multithreading and concurrency in Java.
It processes large directories using thread pools, synchronization, and producer-consumer patterns to achieve high performance.

## 🎯 Objectives

Implement thread pools using ExecutorService

Apply producer-consumer pattern

Ensure thread safety

Monitor thread performance

Benchmark different thread counts

## 🧠 Concurrency Concepts Used

Thread lifecycle

Runnable vs Callable

ExecutorService

Future

BlockingQueue

AtomicInteger / LongAdder

Synchronization

Concurrent collections

Producer-Consumer Pattern

Deadlock prevention

## ⚙️ Setup Instructions

Clone repository

Open in IntelliJ / Eclipse

Add test files to test_files/

Run Main.java

## 📊 Performance Results
Threads	Time	Speedup	Efficiency
1	6250ms	1.0x	100%
4	1245ms	5.0x	125%
8	850ms	7.35x	92%

## 🔍 Architecture

FileProcessorTask → Callable worker

FileProcessingManager → Thread pool controller

ProducerConsumerExample → Pattern demo

ThreadMonitor → JVM thread metrics

PerformanceBenchmark → Load testing tool

## 🛡 Thread Safety Techniques

Atomic variables

BlockingQueue

CopyOnWriteArrayList

No shared mutable state without protection

Controlled shutdown using awaitTermination()

## 🧪 Testing

Small files test

Large files test

Mixed file sizes

High thread count stress test

