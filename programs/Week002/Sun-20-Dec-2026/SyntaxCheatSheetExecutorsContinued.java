// Syntax cheat sheet 2.7 (Sun 20 Dec 2026): Introducing Executor Service, Single Thread Executor, Fixed Thread Pool Executor, Cached Thread Pool Executor, Scheduled Thread Pool Executor, What's the Ideal Pool size?, Callable & Future, Introducing synchronised collections, Countdown latch.
// Only syntax shown in the video segments of the day: freeCodeCamp 1:26:31–2:27:51.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet2_7ExecutorsContinued
{
    public static void main(String[] args) throws Exception
    {
        cachedThreadPool();
        scheduledThreadPool();
        idealPoolSize();
        callableAndFuture();
        synchronizedCollections();
        countDownLatch();
    }

    // 1. Cached thread pool (1:42:18)
    static void cachedThreadPool()
    {
        try (ExecutorService service = Executors.newCachedThreadPool())   // makes threads as needed, reuses idle ones
        {
            for (int i = 0; i < 4; i++)
                service.execute(new Task(i));
        }
    }

    // 2. Scheduled thread pool, awaitTermination, shutdownNow (1:47:56)
    static void scheduledThreadPool()
    {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(1);
        service.scheduleAtFixedRate(new ProbeTask(), 100, 200, TimeUnit.MILLISECONDS);   // task, first delay, period, unit
        try
        {
            if (!service.awaitTermination(700, TimeUnit.MILLISECONDS))   // false if tasks still run after 700 ms
                service.shutdownNow();                     // stops running tasks too, unlike shutdown()
        }
        catch (InterruptedException e)
        {
            service.shutdownNow();
        }
    }

    // 3. Ideal pool size (1:55:00)
    static void idealPoolSize()
    {
        int cores = Runtime.getRuntime().availableProcessors();   // CPU-heavy work: pool size = number of cores
        System.out.println("Cores: " + cores);
        try (ExecutorService service = Executors.newFixedThreadPool(cores))
        {
            for (int i = 0; i < 3; i++)
                service.execute(new Task(i));
        }
    }

    // 4. Callable and Future (2:00:01)
    static void callableAndFuture() throws Exception
    {
        try (ExecutorService service = Executors.newFixedThreadPool(2))
        {
            Future<Integer> result = service.submit(new ReturnValueTask());   // submit() gives a Future
            System.out.println("Result: " + result.get()); // get() waits until the value is ready
            Future<Integer> second = service.submit(new ReturnValueTask());
            second.cancel(true);                           // true: interrupt it if already running
            System.out.println(second.isCancelled() + " " + second.isDone());
        }
    }

    // 5. Synchronized collections (2:09:17)
    static void synchronizedCollections() throws InterruptedException
    {
        List<Integer> list = Collections.synchronizedList(new ArrayList<Integer>());   // every method locks the list
        Thread one = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                list.add(i);
        });
        Thread two = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                list.add(i);
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("Size: " + list.size());        // always 2000
    }

    // 6. CountDownLatch (2:15:42)
    static void countDownLatch() throws InterruptedException
    {
        int numberOfChefs = 3;
        CountDownLatch latch = new CountDownLatch(numberOfChefs);   // count starts at 3
        new Thread(new Chef("Chef A", "Pizza", latch)).start();
        new Thread(new Chef("Chef B", "Pasta", latch)).start();
        new Thread(new Chef("Chef C", "Salad", latch)).start();
        latch.await();                                     // waits until the count reaches 0
        System.out.println("All dishes are ready, start serving");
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

    static class ProbeTask implements Runnable
    {
        @Override
        public void run()
        {
            System.out.println("Probing endpoint for updates");
        }
    }

    static class ReturnValueTask implements Callable<Integer>
    {
        @Override
        public Integer call() throws Exception            // like run(), but returns a value and can throw
        {
            Thread.sleep(200);
            return 12;
        }
    }

    static class Chef implements Runnable
    {
        private final String name;
        private final String dish;
        private final CountDownLatch latch;

        public Chef(String name, String dish, CountDownLatch latch)
        {
            this.name = name;
            this.dish = dish;
            this.latch = latch;
        }

        @Override
        public void run()
        {
            try
            {
                System.out.println(name + " is preparing " + dish);
                Thread.sleep(200);
                System.out.println(name + " has finished preparing " + dish);
                latch.countDown();                         // count goes down by 1
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }
    }
}
