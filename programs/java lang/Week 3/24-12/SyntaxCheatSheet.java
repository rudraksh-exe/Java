// Syntax cheat sheet 3.4 (Thu 24 Dec 2026): What are Semaphores?, What is Mutex?, What is ForkJoinPool, Good Bye & Thank you!, Intro, Java class file and bytecode, Classloading engine.
// Only syntax shown in the video segments of the day: freeCodeCamp: Multithreading for Beginners from 5:00:34 to 5:55:24; JetBrains: JVM Anatomy 101 from 0:00:00 to 0:18:35.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet3_4
{
    public static void main(String[] args) throws Exception
    {
        semaphores();
        forkJoinPool();
    }

    static final Semaphore semaphore = new Semaphore(2);

    static String compute(String key)
    {
        return key + "-value";                             // stands for slow work
    }

    // 1. Semaphore: acquire, release (5:00:34)
    static void semaphores()
    {
        try (ExecutorService service = Executors.newCachedThreadPool())
        {
            for (int i = 1; i <= 4; i++)
                service.execute(new ScrapeTask(i));
        }
    }

    // 2. ForkJoinPool and RecursiveTask: fork, join, compute, invoke (5:19:37)
    static void forkJoinPool()
    {
        int[] arr = new int[100];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++)
            arr[i] = random.nextInt(10) + 1;               // values 1 to 10
        int searchElement = random.nextInt(10) + 1;
        try (ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors()))
        {
            SearchOccurrenceTask task = new SearchOccurrenceTask(arr, 0, arr.length - 1, searchElement);
            int occurrence = pool.invoke(task);            // runs the task and waits for its result
            System.out.println(searchElement + " found " + occurrence + " times");
        }
    }

    static class ScrapeTask implements Runnable
    {
        private final int taskId;

        public ScrapeTask(int taskId)
        {
            this.taskId = taskId;
        }

        @Override
        public void run()
        {
            try
            {
                semaphore.acquire();                       // takes a permit, or waits until one is free
                System.out.println("Scraping data, task " + taskId);
                Thread.sleep(100);
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
            finally
            {
                semaphore.release();                       // gives the permit back
            }
        }
    }

    static class SearchOccurrenceTask extends RecursiveTask<Integer>
    {
        int[] arr;
        int start;
        int end;
        int searchElement;

        public SearchOccurrenceTask(int[] arr, int start, int end, int searchElement)
        {
            this.arr = arr;
            this.start = start;
            this.end = end;
            this.searchElement = searchElement;
        }

        @Override
        protected Integer compute()
        {
            int size = end - start + 1;
            if (size <= 25)                                // small enough: count directly
            {
                int count = 0;
                for (int i = start; i <= end; i++)
                    if (arr[i] == searchElement)
                        count++;
                return count;
            }
            int middle = start + (end - start) / 2;
            SearchOccurrenceTask task1 = new SearchOccurrenceTask(arr, start, middle, searchElement);
            SearchOccurrenceTask task2 = new SearchOccurrenceTask(arr, middle + 1, end, searchElement);
            task1.fork();                                  // runs in parallel on the pool
            task2.fork();
            return task1.join() + task2.join();            // waits for both results
        }
    }
}
