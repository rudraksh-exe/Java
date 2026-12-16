// Syntax cheat sheet 2.5 (Sat 19 Dec 2026): Records, Instructor & Course Introduction, Introduction to Multithreading, What's sequential Execution, Creating threads using Runnable interface, Creating threads using Thread class, Difference between two approaches of creating threads, Join method in Java, What are Daemon Threads?, Math Functions, If Statements, Logical Operators, Comparison Operators, Weight Converter Program, While Loops, Building a Guessing Game, Building the Car Game, For Loops, Nested Loops.
// Only syntax shown in the video segments of the day: Telusko: Complete Java Development: Spring Boot, Microservices, Spring AI from 13:12:10 to 13:32:51; freeCodeCamp: Multithreading for Beginners from 0:00:00 to 0:39:12; Mosh: Python Full Course for Beginners from 0:55:04 to 1:55:50.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_5
{
    public static void main(String[] args) throws InterruptedException
    {
        records();
        creatingThreads();
        joinMethod();
        daemonThreads();                                   // kept last: the JVM stops the daemon when main ends
    }

    // 1. Records (13:12:10)
    static void records()
    {
        Alien a1 = new Alien(1, "Navin");
        Alien a2 = new Alien(1, "Navin");
        System.out.println(a1);                            // toString() is made by itself
        System.out.println(a1.name() + " " + a1.equals(a2));   // getters are id() and name()
        try
        {
            Alien a3 = new Alien(0, "Zero");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e);
        }
    }

    // 2. Creating threads: Runnable, Thread, lambda (0:17:27, threads course)
    static void creatingThreads() throws InterruptedException
    {
        Thread thread1 = new Thread(new Thread1());        // Runnable object given to a Thread
        Thread thread2 = new Thread2();                    // child class of Thread
        Thread thread3 = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread3: " + i);
        });
        thread1.start();
        thread2.start();
        thread3.start();
        thread1.join();
        thread2.join();
        thread3.join();
    }

    // 3. join: wait for a thread to finish (0:25:46)
    static void joinMethod() throws InterruptedException
    {
        Thread worker = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("worker " + i);
        });
        worker.start();
        worker.join();                                     // main waits here until worker ends
        System.out.println("main continues after join");
    }

    // 4. Daemon threads (0:33:35)
    static void daemonThreads() throws InterruptedException
    {
        Thread background = new Thread(() ->
        {
            while (true)                                   // never ends by itself
            {
                System.out.println("daemon working in background");
                try
                {
                    Thread.sleep(100);
                }
                catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread user = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("user thread " + i);
                try
                {
                    Thread.sleep(120);
                }
                catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }
        });
        background.setDaemon(true);                        // JVM will not wait for this thread
        background.start();
        user.start();
        user.join();
        System.out.println("main ends, so the daemon is stopped too");
    }

    record Alien(int id, String name)
    {
        public Alien                                       // compact constructor: checks the values
        {
            if (id == 0)
                throw new IllegalArgumentException("id cannot be zero");
        }
    }

    static class Thread1 implements Runnable
    {
        @Override
        public void run()
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread1: " + i);
        }
    }

    static class Thread2 extends Thread
    {
        @Override
        public void run()
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread2: " + i);
        }
    }
}
