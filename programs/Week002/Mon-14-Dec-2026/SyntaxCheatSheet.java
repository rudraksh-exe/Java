// Syntax cheat sheet 2.1 (Mon 14 Dec 2026): Threads and multiple threads, Thread priority, sleep, Runnable and lambda, Race condition, synchronized, thread states.
// Only syntax shown in the video segments of the day: Telusko 10:13:50–11:00:10.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_1
{
    public static void main(String[] args) throws Exception
    {
        threads();
    }

    // 1. Threads: extends Thread, Runnable, lambda, sleep, priority, synchronized, join (10:13:50)
    static void threads() throws InterruptedException
    {
        Hi t1 = new Hi();
        Runnable hello = () ->
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("Hello");
                try
                {
                    Thread.sleep(10);
                }
                catch (InterruptedException e)
                {
                    System.out.println(e);
                }
            }
        };
        Thread t2 = new Thread(hello);
        t2.setPriority(Thread.MAX_PRIORITY);               // 1 to 10, only a suggestion
        t1.start();
        t2.start();
        t1.join();                                         // main waits for t1 and t2
        t2.join();
        Counter c = new Counter();
        Runnable inc = () ->
        {
            for (int i = 1; i <= 1000; i++)
                c.increment();
        };
        Thread a = new Thread(inc);
        Thread b = new Thread(inc);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println(c.count);                       // 2000 because increment() is synchronized
    }

    static class Hi extends Thread
    {
        public void run()
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("Hi");
                try
                {
                    Thread.sleep(10);
                }
                catch (InterruptedException e)
                {
                    System.out.println(e);
                }
            }
        }
    }

    static class Counter
    {
        int count;

        public synchronized void increment()
        {
            count++;
        }
    }
}
