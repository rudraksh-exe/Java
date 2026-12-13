// Syntax cheat sheet 3.1 (Mon 21 Dec 2026): Producer & Consumer using wait & notify, Introducing Executor Service, Single Thread Executor, Fixed Thread Pool Executor, Cached Thread Pool Executor, Scheduled Thread Pool Executor, Lambda and higher-order functions: map, filter, reduce, Classes and objects: init, methods, inheritance, super.
// Only syntax shown in the video segments of the day: freeCodeCamp 1:14:58–1:55:00; Dave Gray 5:32:43–6:12:28.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet3_1
{
    public static void main(String[] args) throws InterruptedException
    {
        producerConsumer();
        singleThreadExecutor();
        fixedThreadPool();
    }

    static final Object lock = new Object();

    // 1. Producer and consumer with wait and notify (1:14:58)
    static void producerConsumer() throws InterruptedException
    {
        Worker worker = new Worker(2, 0);                  // container holds at most 2 numbers
        Thread producer = new Thread(() ->
        {
            try
            {
                worker.produce();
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
                worker.consume();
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

    // 2. ExecutorService: single thread executor (1:30:20)
    static void singleThreadExecutor()
    {
        try (ExecutorService service = Executors.newSingleThreadExecutor())   // closed by itself after the tasks
        {
            for (int i = 0; i < 3; i++)
                service.execute(new Task(i));              // tasks run one after another on one thread
        }
        // without try-with-resources: call service.shutdown(); when done
    }

    // 3. Fixed thread pool (1:36:32)
    static void fixedThreadPool()
    {
        try (ExecutorService service = Executors.newFixedThreadPool(2))   // 2 threads share all the tasks
        {
            for (int i = 0; i < 5; i++)
                service.execute(new Task(i));
        }
    }

    static class Worker
    {
        private int sequence = 0;
        private final int top;
        private final int bottom;
        private final List<Integer> container;
        private final Object lock = new Object();

        public Worker(int top, int bottom)
        {
            this.top = top;
            this.bottom = bottom;
            this.container = new ArrayList<Integer>();
        }

        public void produce() throws InterruptedException
        {
            synchronized (lock)
            {
                while (sequence < 6)                       // the course uses while (true)
                {
                    if (container.size() == top)
                    {
                        System.out.println("Container full, waiting for items to be removed");
                        lock.wait();
                    }
                    else
                    {
                        System.out.println(sequence + " added to the container");
                        container.add(sequence++);
                        lock.notify();
                    }
                    Thread.sleep(50);
                }
            }
        }

        public void consume() throws InterruptedException
        {
            synchronized (lock)
            {
                int consumed = 0;
                while (consumed < 6)
                {
                    if (container.size() == bottom)
                    {
                        System.out.println("Container empty, waiting for items to be added");
                        lock.wait();
                    }
                    else
                    {
                        System.out.println(container.remove(0) + " removed from the container");
                        consumed++;
                        lock.notify();
                    }
                    Thread.sleep(50);
                }
            }
        }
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
                throw new RuntimeException(e);             // wraps the checked exception
            }
        }
    }
}
