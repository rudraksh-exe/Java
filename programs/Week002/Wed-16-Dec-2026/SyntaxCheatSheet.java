// Syntax cheat sheet 2.3 (Wed 16 Dec 2026): Race condition, synchronized, thread states, Collection API, List and ArrayList, Set and Map, Lists, Tuples, Dictionaries.
// Only syntax shown in the video segments of the day: Telusko 10:47:45–11:37:32; Dave Gray 1:42:15–2:32:55.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_3
{
    public static void main(String[] args) throws Exception
    {
        threads();
        collections();
    }

    // 1. Threads: extends Thread, Runnable, lambda, sleep, priority, synchronized, join (10:15:25)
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

    // 2. Collection API, List, ArrayList, generics (11:05:55)
    static void collections()
    {
        List<Integer> nums = new ArrayList<Integer>();     // <Integer>: only integers allowed
        nums.add(6);
        nums.add(5);
        nums.add(8);
        for (int n : nums)
            System.out.print(n + " ");
        System.out.println("| get(1) = " + nums.get(1) + ", indexOf(8) = " + nums.indexOf(8));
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
