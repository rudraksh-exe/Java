// Syntax cheat sheet 3.3 (Wed 23 Dec 2026): Concurrent Map, Cyclic Barrier, Exchanger, Virtual environments and pip: requests, File operations: open, read, write, append, delete.
// Only syntax shown in the video segments of the day: freeCodeCamp 2:41:45–3:22:52; Dave Gray 6:53:59–7:46:00.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_3
{
    public static void main(String[] args) throws Exception
    {
        concurrentMap();
        cyclicBarrier();
        exchanger();
    }

    static final Map<String, String> cache = new ConcurrentHashMap<String, String>();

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
