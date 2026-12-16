// Syntax cheat sheet 2.6 (Sun 20 Dec 2026): What is Thread priority?, What are synchronised blocks?, Problems of using synchronised blocks, Wait & Notify, Producer & Consumer using wait & notify, Introducing Executor Service, Single Thread Executor, Fixed Thread Pool Executor, Lists, 2D Lists, List Methods, Tuples, Unpacking, Dictionaries, Emoji Converter, Functions, Parameters, Keyword Arguments, Return Statement.
// Only syntax shown in the video segments of the day: freeCodeCamp: Multithreading for Beginners from 0:39:12 to 1:42:18; Mosh: Python Full Course for Beginners from 1:55:50 to 2:48:55.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_6
{
    public static void main(String[] args) throws InterruptedException
    {
        threadPriority();
        synchronizedMethod();
        synchronizedBlocks();
        waitAndNotify();
        producerConsumer();
        singleThreadExecutor();
        fixedThreadPool();
    }

    static int counter = 0;

    static int counter1 = 0;

    static int counter2 = 0;

    static final Object lock = new Object();

    static final Object lock1 = new Object();

    static final Object lock2 = new Object();

    // 1. Thread priority and name (0:39:12)
    static void threadPriority() throws InterruptedException
    {
        System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
        Thread one = new Thread(() -> System.out.println(Thread.currentThread().getName() + " says hi"));
        one.setPriority(Thread.MAX_PRIORITY);              // 10; only a hint to the scheduler
        one.start();
        one.join();
    }

    // 2. synchronized method (0:43:51)
    static synchronized void increment()
    {
        counter++;                                         // one thread at a time
    }

    static void synchronizedMethod() throws InterruptedException
    {
        Thread one = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++)
                increment();
        });
        Thread two = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++)
                increment();
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("Counter: " + counter);         // always 20000
    }

    // 3. synchronized blocks with separate locks (0:54:09)
    static void increment1()
    {
        synchronized (lock1)                               // only this block is locked, on lock1
        {
            counter1++;
        }
    }

    static void increment2()
    {
        synchronized (lock2)                               // different lock, so it can run alongside increment1
        {
            counter2++;
        }
    }

    static void synchronizedBlocks() throws InterruptedException
    {
        Thread one = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++)
                increment1();
        });
        Thread two = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++)
                increment2();
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println(counter1 + " " + counter2);
    }

    // 4. wait and notify (1:05:35)
    static void methodOne() throws InterruptedException
    {
        synchronized (lock)
        {
            System.out.println("Hello from method one");
            lock.wait();                                   // releases the lock and waits
            System.out.println("Back again in method one");
        }
    }

    static void methodTwo()
    {
        synchronized (lock)
        {
            System.out.println("Hello from method two");
            lock.notify();                                 // wakes one waiting thread once this block ends
            System.out.println("Method two still holds the lock");
        }
    }

    static void waitAndNotify() throws InterruptedException
    {
        Thread thread1 = new Thread(() ->
        {
            try
            {
                methodOne();
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        });
        Thread thread2 = new Thread(() -> methodTwo());
        thread1.start();
        Thread.sleep(100);                                 // lets thread1 reach wait() first
        thread2.start();
        thread1.join();
        thread2.join();
    }

    // 5. Producer and consumer with wait and notify (1:14:58)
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

    // 6. ExecutorService: single thread executor (1:30:20)
    static void singleThreadExecutor()
    {
        try (ExecutorService service = Executors.newSingleThreadExecutor())   // closed by itself after the tasks
        {
            for (int i = 0; i < 3; i++)
                service.execute(new Task(i));              // tasks run one after another on one thread
        }
        // without try-with-resources: call service.shutdown(); when done
    }

    // 7. Fixed thread pool (1:36:32)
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
