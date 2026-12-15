Assignment06

Java Multi-Client Task Simulator Assignment 06 - Multi-Client Task Simulator

Project Description

This project is developed as part of the Network Programming course. It is a Java console application that simulates multiple concurrent client requests using a fixed ExecutorService thread pool, tracks active client IDs safely, counts completed tasks atomically, and performs an orderly shutdown.

Student Information

- Student Name: Hamid Noori
- Lecturer Name: Roheed Khaliqyar
- Project Name: Assignment06
- Package Name: project_6
- Java Class: MultiClientTaskSimulator.java

Technologies Used

- Java Programming Language
- Java Concurrency (java.util.concurrent)
- Eclipse IDE

Main Features

- Implement ClientTask using the Runnable interface.
- Simulate 24 concurrent client connections (at least 20 clients).
- Execute client tasks using a fixed ExecutorService thread pool (4 worker threads).
- Maintain a thread-safe count of completed clients using AtomicInteger.
- Maintain a thread-safe collection of active client IDs using ConcurrentHashMap.newKeySet().
- Display worker thread names, active client lists, and task status ([START], [DONE], [EXIT]).
- Perform an orderly thread pool shutdown using shutdown() and awaitTermination().

Testing

The application was tested in Eclipse IDE with 24 simulated clients and a fixed thread pool of 4 worker threads. The console output confirmed concurrent execution across pool-1-thread-1 to pool-1-thread-4, accurate active client tracking, and completion of all 24 clients before orderly shutdown.

Files Included

- "MultiClientTaskSimulator.java" - Java source code containing ClientTask and MultiClientTaskSimulator.
- "Assignment06_Report.docx" and "Assignment06_Report.pdf" - Project reports with execution screenshots.
- Screenshots of Eclipse Console execution.

Conclusion

This project demonstrates how multithreading, thread pools, atomic variables, and concurrent collections prevent race conditions and manage concurrent client workloads safely in Java.

Prepared by: Hamid Noori
