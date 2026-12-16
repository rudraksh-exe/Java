// Syntax cheat sheet 3.2 (Tue 22 Dec 2026): Concurrent Map, Cyclic Barrier, Exchanger, Copy on write array, Why do we need Locks?, Condition on Locks.
// Only syntax shown in the video segments of the day: freeCodeCamp: Multithreading for Beginners from 2:41:45 till 3:58:58.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_2
{
    public static void main(String[] args) throws Exception
    {
        concurrentMap();
        cyclicBarrier();
        exchanger();
        copyOnWriteArray();
        conditionOnLocks();
    }

    static final Map<String, String> cache = new ConcurrentHashMap<String, String>();

    static final Queue<Integer> buffer = new LinkedList<Integer>();

    static final int CAPACITY = 2;

    static final Lock bufferLock = new ReentrantLock();

    static final Condition bufferNotFull = bufferLock.newCondition();

    static final Condition bufferNotEmpty = bufferLock.newCondition();

    // 1. ConcurrentHashMap as a cache (2:41:45)
    static String compute(String key)
    {
        return key + "-value";                             // stands for slow work
    }

    static String getCachedValue(String key)
    {
        String value = cache.get(key);
        if (value == null)                                 // not cached yet
        {
            value = compute(key);
            cache.put(key, value);
        }
        return value;
    }

    static void concurrentMap() throws InterruptedException
    {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < 3; i++)
        {
            String key = "key" + (i % 2);
            threads[i] = new Thread(() -> System.out.println(key + " -> " + getCachedValue(key)));
            threads[i].start();
        }
        for (int i = 0; i < 3; i++)
            threads[i].join();
    }

    // 2. CyclicBarrier (2:54:38)
    static void cyclicBarrier() throws InterruptedException
    {
        int groupSize = 3;
        CyclicBarrier barrier = new CyclicBarrier(groupSize, () -> System.out.println("All tourists arrived, next stage"));   // runs once all arrive
        Thread[] tourists = new Thread[groupSize];
        for (int i = 0; i < groupSize; i++)
        {
            tourists[i] = new Thread(new Tourist(i, barrier));
            tourists[i].start();
        }
        for (int i = 0; i < groupSize; i++)
            tourists[i].join();
    }

    // 3. Exchanger (3:09:44)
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

    // 4. CopyOnWriteArrayList (3:22:52)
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

    // 5. Lock and Condition: lock, unlock, newCondition, await, signal (3:36:58)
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

    static class Tourist implements Runnable
    {
        private final int touristId;
        private final CyclicBarrier barrier;

        public Tourist(int touristId, CyclicBarrier barrier)
        {
            this.touristId = touristId;
            this.barrier = barrier;
        }

        @Override
        public void run()
        {
            try
            {
                Thread.sleep(touristId * 100);
                System.out.println("Tourist " + touristId + " arrived");
                barrier.await();                           // waits for the whole group; then the barrier resets
            }
            catch (InterruptedException | BrokenBarrierException e)
            {
                throw new RuntimeException(e);
            }
        }
    }
}
