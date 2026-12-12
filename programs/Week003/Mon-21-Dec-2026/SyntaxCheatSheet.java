// Syntax cheat sheet 3.1 (Mon 21 Dec 2026): Blocking Queue, Concurrent Map, Cyclic Barrier.
// Only syntax shown in the video segments of the day: freeCodeCamp 2:27:51–3:09:44.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_1
{
    public static void main(String[] args) throws Exception
    {
        blockingQueue();
        concurrentMap();
        cyclicBarrier();
    }

    static final Map<String, String> cache = new ConcurrentHashMap<String, String>();

    // 1. BlockingQueue: put, take, offer, poll, peek (2:27:51)
    static void blockingQueue() throws InterruptedException
    {
        BlockingQueue<Integer> taskQueue = new ArrayBlockingQueue<Integer>(2);   // holds at most 2
        Thread producer = new Thread(() ->
        {
            try
            {
                for (int i = 1; i <= 4; i++)
                {
                    taskQueue.put(i);                      // waits while the queue is full
                    System.out.println("Task produced: " + i);
                }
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
                {
                    int task = taskQueue.take();           // waits while the queue is empty
                    System.out.println("Task consumed: " + task);
                    Thread.sleep(50);
                }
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
        System.out.println(taskQueue.offer(7) + " " + taskQueue.peek() + " " + taskQueue.poll() + " " + taskQueue.poll());   // never wait
    }

    // 2. ConcurrentHashMap as a cache (2:41:45)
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

    // 3. CyclicBarrier (2:54:38)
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

    static class Task implements Runnable
    {
        private final int taskId;

        public Task(int taskId)
        {
            this.taskId = taskId;
        }

        @Override
        public void run()
        {
            System.out.println("Task " + taskId + " run by " + Thread.currentThread().getName());
            try
            {
                Thread.sleep(100);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }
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
