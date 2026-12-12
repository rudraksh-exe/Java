// Syntax cheat sheet 3.2 (Tue 22 Dec 2026): Exchanger, Copy on write array, Why do we need Locks?, Condition on Locks, Reentrant Locks.
// Only syntax shown in the video segments of the day: freeCodeCamp 3:09:44–4:09:31.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_2
{
    public static void main(String[] args) throws Exception
    {
        exchanger();
        copyOnWriteArray();
        conditionOnLocks();
        reentrantLocks();
    }

    static final Queue<Integer> buffer = new LinkedList<Integer>();

    static final int CAPACITY = 2;

    static final Lock bufferLock = new ReentrantLock();

    static final Condition bufferNotFull = bufferLock.newCondition();

    static final Condition bufferNotEmpty = bufferLock.newCondition();

    static final ReentrantLock nestedLock = new ReentrantLock();

    // 1. Exchanger (3:09:44)
    static void exchanger() throws InterruptedException
    {
        Exchanger<Integer> exchanger = new Exchanger<Integer>();
        Thread first = new Thread(() ->
        {
            try
            {
                int received = exchanger.exchange(10);     // waits for the other thread, then both swap values
                System.out.println("First thread got " + received);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });
        Thread second = new Thread(() ->
        {
            try
            {
                int received = exchanger.exchange(20);
                System.out.println("Second thread got " + received);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });
        first.start();
        second.start();
        first.join();
        second.join();
    }

    // 2. CopyOnWriteArrayList (3:22:52)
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

    // 3. Lock and Condition: lock, unlock, newCondition, await, signal (3:36:58)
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

    // 4. ReentrantLock: lock again, getHoldCount, tryLock (3:58:58)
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
}
