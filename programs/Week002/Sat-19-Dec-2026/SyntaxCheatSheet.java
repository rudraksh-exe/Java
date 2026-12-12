// Syntax cheat sheet 2.6 (Sat 19 Dec 2026): Instructor & Course Introduction, Introduction to Multithreading, What's sequential Execution, Creating threads using Runnable interface, Creating threads using Thread class, Difference between two approaches of creating threads, Join method in Java, What are Daemon Threads?, What is Thread priority?, What are synchronised blocks?, Problems of using synchronised blocks, Wait & Notify, Producer & Consumer using wait & notify.
// Only syntax shown in the video segments of the day: freeCodeCamp 0:00:00–1:26:31.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_6
{
    public static void main(String[] args) throws InterruptedException
    {
        creatingThreads();
        joinMethod();
        threadPriority();
        synchronizedMethod();
        synchronizedBlocks();
        waitAndNotify();
        producerConsumer();
        daemonThreads();                                   // kept last: the JVM stops the daemon when main ends
    }

    static int counter = 0;

    static int counter1 = 0;

    static int counter2 = 0;

    static final Object lock = new Object();

    static final Object lock1 = new Object();

    static final Object lock2 = new Object();

    // 1. Creating threads: Runnable, Thread, lambda (0:17:27, threads course)
    static void creatingThreads() throws InterruptedException
    {
        Thread thread1 = new Thread(new Thread1());        // Runnable object given to a Thread
        Thread thread2 = new Thread2();                    // child class of Thread
        Thread thread3 = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread3: " + i);
        });
        thread1.start();
        thread2.start();
        thread3.start();
        thread1.join();
        thread2.join();
        thread3.join();
    }

    // 2. join: wait for a thread to finish (0:25:46)
    static void joinMethod() throws InterruptedException
    {
        Thread worker = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("worker " + i);
        });
        worker.start();
        worker.join();                                     // main waits here until worker ends
        System.out.println("main continues after join");
    }

    // 3. Daemon threads (0:33:35)
    static void daemonThreads() throws InterruptedException
    {
        Thread background = new Thread(() ->
        {
            while (true)                                   // never ends by itself
            {
                System.out.println("daemon working in background");
                try
                {
                    Thread.sleep(100);
                }
                catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread user = new Thread(() ->
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("user thread " + i);
                try
                {
                    Thread.sleep(120);
                }
                catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }
        });
        background.setDaemon(true);                        // JVM will not wait for this thread
        background.start();
        user.start();
        user.join();
        System.out.println("main ends, so the daemon is stopped too");
    }

    // 4. Thread priority and name (0:39:12)
    static void threadPriority() throws InterruptedException
    {
        System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
        Thread one = new Thread(() -> System.out.println(Thread.currentThread().getName() + " says hi"));
        one.setPriority(Thread.MAX_PRIORITY);              // 10; only a hint to the scheduler
        one.start();
        one.join();
    }

    // 5. synchronized method (0:43:51)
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

    // 6. synchronized blocks with separate locks (0:54:09)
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

    // 7. wait and notify (1:05:35)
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

    // 8. Producer and consumer with wait and notify (1:14:58)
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

    static class Thread1 implements Runnable
    {
        @Override
        public void run()
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread1: " + i);
        }
    }

    static class Thread2 extends Thread
    {
        @Override
        public void run()
        {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread2: " + i);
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
}
