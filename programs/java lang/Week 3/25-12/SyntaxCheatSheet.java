// Syntax cheat sheet 3.5 (Fri 25 Dec 2026): Visibility Problem in Java, Deadlocks in Java, What are Atomic Variables?, What are Semaphores?, Higher Order Functions, Callbacks, Decorators (Logger), Decorators (Memoize), Context Manager, Context Manager (Example).
// Only syntax shown in the video segments of the day: freeCodeCamp 4:21:19–5:17:08; recluze 1:04:47–1:45:01.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_5
{
    public static void main(String[] args) throws Exception
    {
        visibility();
        atomicVariables();
    }

    static volatile boolean flag = false;

    static final AtomicInteger atomicCounter = new AtomicInteger(0);

    // 1. Visibility problem and volatile (4:21:19)
    static void visibility() throws InterruptedException
    {
        Thread watcher = new Thread(() ->
        {
            while (!flag)
            {
                // keeps checking; volatile makes sure the change is seen
            }
            System.out.println("Watcher saw the flag change");
        });
        watcher.start();
        Thread.sleep(100);
        flag = true;
        watcher.join();
    }

    // 2. Atomic variables (4:48:22)
    static void atomicVariables() throws InterruptedException
    {
        Thread one = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                atomicCounter.incrementAndGet();           // ++ done as one safe step
        });
        Thread two = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                atomicCounter.incrementAndGet();
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("Atomic counter: " + atomicCounter.get());   // always 2000
    }
}
