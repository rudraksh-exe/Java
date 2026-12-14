// Syntax cheat sheet 3.4 (Thu 24 Dec 2026): Copy on write array, Why do we need Locks?, Condition on Locks, Reentrant Locks, Read Write Locks, Logging, Testing 1, Testing 2, List Mutability, Generators, Generators Case Study.
// Only syntax shown in the video segments of the day: freeCodeCamp 3:22:52–4:21:19; recluze 0:07:39–1:04:47.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_4
{
    public static void main(String[] args) throws Exception
    {
        copyOnWriteArray();
        conditionOnLocks();
        reentrantLocks();
        readWriteLocks();
    }

    static final Queue<Integer> buffer = new LinkedList<Integer>();

    static final int CAPACITY = 2;

    static final Lock bufferLock = new ReentrantLock();

    static final Condition bufferNotFull = bufferLock.newCondition();

    static final Condition bufferNotEmpty = bufferLock.newCondition();

    static final ReentrantLock nestedLock = new ReentrantLock();

    static int sharedCount = 0;

    static final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    static final Lock readLock = readWriteLock.readLock();

    static final Lock writeLock = readWriteLock.writeLock();

    // 1. CopyOnWriteArrayList (3:22:52)
    static void copyOnWriteArray() throws InterruptedException
    {
        List<Integer> list = new CopyOnWriteArrayList<Integer>(Arrays.asList(0, 0, 0, 0));   // every write makes a new copy
        Random random = new Random();
        Thread writer = new Thread(() ->
        {
            for (int i = 0; i < 3; i++)
                list.set(random.nextInt(list.size()), random.nextInt(10));   // random index, random value 0 to 9
        });
        Thread reader = new Thread(() -> System.out.println("Reader sees " + list));   // reads safely while writes happen
        writer.start();
        reader.start();
        writer.join();
        reader.join();
        System.out.println("Final " + list);
    }

    // 2. Lock and Condition: lock, unlock, newCondition, await, signal (3:36:58)
    static void produce(int value) throws InterruptedException
    {
        bufferLock.lock();
        try
        {
            while (buffer.size() == CAPACITY)
                bufferNotFull.await();                     // releases the lock and waits for a signal
            buffer.offer(value);
            System.out.println("Produced " + value);
            bufferNotEmpty.signal();                       // wakes one waiting consumer
        }
        finally
        {
            bufferLock.unlock();                           // always unlock in finally
        }
    }

    static void consume() throws InterruptedException
    {
        bufferLock.lock();
        try
        {
            while (buffer.isEmpty())
                bufferNotEmpty.await();
            int value = buffer.poll();
            System.out.println("Consumed " + value);
            bufferNotFull.signal();
        }
        finally
        {
            bufferLock.unlock();
        }
    }

    static void conditionOnLocks() throws InterruptedException
    {
        Thread producer = new Thread(() ->
        {
            try
            {
                for (int i = 1; i <= 4; i++)
                    produce(i);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });
        Thread consumer = new Thread(() ->
        {
            try
            {
                for (int i = 1; i <= 4; i++)
                    consume();
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }

    // 3. ReentrantLock: lock again, getHoldCount, tryLock (3:58:58)
    static void outerMethod()
    {
        nestedLock.lock();
        try
        {
            System.out.println("Outer method, hold count " + nestedLock.getHoldCount());
            innerMethod();                                 // same thread can take the same lock again
        }
        finally
        {
            nestedLock.unlock();
        }
    }

    static void innerMethod()
    {
        nestedLock.lock();
        try
        {
            System.out.println("Inner method, hold count " + nestedLock.getHoldCount());
        }
        finally
        {
            nestedLock.unlock();
        }
    }

    static void reentrantLocks() throws InterruptedException
    {
        outerMethod();
        if (nestedLock.tryLock(100, TimeUnit.MILLISECONDS))   // gives up after 100 ms instead of waiting forever
        {
            try
            {
                System.out.println("Got the lock with tryLock");
            }
            finally
            {
                nestedLock.unlock();
            }
        }
        // new ReentrantLock(true) makes a fair lock: the longest waiting thread goes first
    }

    // 4. ReadWriteLock (4:09:31)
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
}
