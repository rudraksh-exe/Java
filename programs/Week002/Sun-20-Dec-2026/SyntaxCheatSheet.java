// Syntax cheat sheet 2.7 (Sun 20 Dec 2026): Introducing Executor Service, Single Thread Executor, Fixed Thread Pool Executor, Cached Thread Pool Executor, Scheduled Thread Pool Executor, What's the Ideal Pool size?, Callable & Future, Introducing synchronised collections, Countdown latch.
// Only syntax shown in the video segments of the day: freeCodeCamp 1:26:31–2:27:51.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_7
{
    public static void main(String[] args) throws InterruptedException
    {
        singleThreadExecutor();
        fixedThreadPool();
    }

    // 1. ExecutorService: single thread executor (1:30:20)
    static void singleThreadExecutor()
    {
        try (ExecutorService service = Executors.newSingleThreadExecutor())   // closed by itself after the tasks
        {
            for (int i = 0; i < 3; i++)
                service.execute(new Task(i));              // tasks run one after another on one thread
        }
        // without try-with-resources: call service.shutdown(); when done
    }

    // 2. Fixed thread pool (1:36:32)
    static void fixedThreadPool()
    {
        try (ExecutorService service = Executors.newFixedThreadPool(2))   // 2 threads share all the tasks
        {
            for (int i = 0; i < 5; i++)
                service.execute(new Task(i));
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
