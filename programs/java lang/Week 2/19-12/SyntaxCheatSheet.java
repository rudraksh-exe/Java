// Syntax cheat sheet 2.6 (Sat 19 Dec 2026): Records, Instructor & Course Introduction, Introduction to Multithreading, What's sequential Execution, Creating threads using Runnable interface, Creating threads using Thread class, Difference between two approaches of creating threads, Scope: local, global, nonlocal, Closures.
// Only syntax shown in the video segments of the day: Telusko 13:12:10–13:32:51; freeCodeCamp 0:00:00–0:25:46; Dave Gray 3:37:55–4:16:16.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_6
{
    public static void main(String[] args) throws InterruptedException
    {
        records();
        creatingThreads();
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
