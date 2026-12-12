// Syntax cheat sheet 3.3 (Wed 23 Dec 2026): Read Write Locks, Visibility Problem in Java, Deadlocks in Java, What are Atomic Variables?.
// Only syntax shown in the video segments of the day: freeCodeCamp 4:09:31–5:00:34.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_3
{
    public static void main(String[] args) throws Exception
    {
        readWriteLocks();
        visibility();
        atomicVariables();
    }

    static int sharedCount = 0;

    static final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    static final Lock readLock = readWriteLock.readLock();

    static final Lock writeLock = readWriteLock.writeLock();

    static volatile boolean flag = false;

    static final AtomicInteger atomicCounter = new AtomicInteger(0);

    // 1. ReadWriteLock (4:09:31)
    static void incrementShared()
    {
        writeLock.lock();                                  // one writer, and no readers meanwhile
        try
        {
            sharedCount++;
        }
        finally
        {
            writeLock.unlock();
        }
    }

    static int readShared()
    {
        readLock.lock();                                   // many readers can hold it together
        try
        {
            return sharedCount;
        }
        finally
        {
            readLock.unlock();
        }
    }

    static void readWriteLocks() throws InterruptedException
    {
        Thread writer = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                incrementShared();
        });
        Thread reader = new Thread(() -> System.out.println("Reader sees " + readShared()));
        writer.start();
        reader.start();
        writer.join();
        reader.join();
        System.out.println("Shared count: " + readShared());
    }

    // 2. Visibility problem and volatile (4:21:19)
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

    // 3. Atomic variables (4:48:22)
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
