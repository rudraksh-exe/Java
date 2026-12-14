// Syntax cheat sheet 3.1 (Mon 21 Dec 2026): Producer & Consumer using wait & notify, Introducing Executor Service, Single Thread Executor, Fixed Thread Pool Executor, Cached Thread Pool Executor, Scheduled Thread Pool Executor, Lambda and higher-order functions: map, filter, reduce, Classes and objects: init, methods, inheritance, super.
// Only syntax shown in the video segments of the day: freeCodeCamp 1:14:58–1:55:00; Dave Gray 5:32:43–6:12:28.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_1Concurrency
{
    public static void main(String[] args) throws Exception
    {
        cachedThreadPool();
        scheduledThreadPool();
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
}
