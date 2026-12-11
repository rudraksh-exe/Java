// Syntax cheat sheet 2.1 (Mon 14 Dec 2026): threads course from the cached thread pool to ForkJoinPool.
// Only syntax shown in the freeCodeCamp threads course up to 5:53:14, on top of the Telusko core Java part.
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

class SyntaxCheatSheet2_1
{
    static final Map<String, String> cache = new ConcurrentHashMap<String, String>();
    static final Queue<Integer> buffer = new LinkedList<Integer>();
    static final int CAPACITY = 2;
    static final Lock bufferLock = new ReentrantLock();
    static final Condition bufferNotFull = bufferLock.newCondition();
    static final Condition bufferNotEmpty = bufferLock.newCondition();
    static final ReentrantLock nestedLock = new ReentrantLock();
    static int sharedCount = 0;
    static final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    static final Lock readLock = readWriteLock.readLock();
    static final Lock writeLock = readWriteLock.writeLock();
    static volatile boolean flag = false;
    static final AtomicInteger atomicCounter = new AtomicInteger(0);
    static final Semaphore semaphore = new Semaphore(2);

    public static void main(String[] args) throws Exception
    {
        cachedThreadPool();
        scheduledThreadPool();
        idealPoolSize();
        callableAndFuture();
        synchronizedCollections();
        countDownLatch();
        blockingQueue();
        concurrentMap();
        cyclicBarrier();
        exchanger();
        copyOnWriteArray();
        conditionOnLocks();
        reentrantLocks();
        readWriteLocks();
        visibility();
        atomicVariables();
        semaphores();
        forkJoinPool();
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

    // 7. BlockingQueue: put, take, offer, poll, peek (2:27:51)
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

    // 8. ConcurrentHashMap as a cache (2:41:45)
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

    // 9. CyclicBarrier (2:54:38)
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

    // 10. Exchanger (3:09:44)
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

    // 11. CopyOnWriteArrayList (3:22:52)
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

    // 12. Lock and Condition: lock, unlock, newCondition, await, signal (3:36:58)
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

    // 13. ReentrantLock: lock again, getHoldCount, tryLock (3:58:58)
    static void outerMethod()
    {
        nestedLock.lock();
        try
        {
            System.out.println("Outer method, hold count " + nestedLock.getHoldCount());
            innerMethod();                                 // same thread can take the same lock again
        }
        finally
        {
            nestedLock.unlock();
        }
    }

    static void innerMethod()
    {
        nestedLock.lock();
        try
        {
            System.out.println("Inner method, hold count " + nestedLock.getHoldCount());
        }
        finally
        {
            nestedLock.unlock();
        }
    }

    static void reentrantLocks() throws InterruptedException
    {
        outerMethod();
        if (nestedLock.tryLock(100, TimeUnit.MILLISECONDS))   // gives up after 100 ms instead of waiting forever
        {
            try
            {
                System.out.println("Got the lock with tryLock");
            }
            finally
            {
                nestedLock.unlock();
            }
        }
        // new ReentrantLock(true) makes a fair lock: the longest waiting thread goes first
    }

    // 14. ReadWriteLock (4:09:31)
    static void incrementShared()
    {
        writeLock.lock();                                  // one writer, and no readers meanwhile
        try
        {
            sharedCount++;
        }
        finally
        {
            writeLock.unlock();
        }
    }

    static int readShared()
    {
        readLock.lock();                                   // many readers can hold it together
        try
        {
            return sharedCount;
        }
        finally
        {
            readLock.unlock();
        }
    }

    static void readWriteLocks() throws InterruptedException
    {
        Thread writer = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                incrementShared();
        });
        Thread reader = new Thread(() -> System.out.println("Reader sees " + readShared()));
        writer.start();
        reader.start();
        writer.join();
        reader.join();
        System.out.println("Shared count: " + readShared());
    }

    // 15. Visibility problem and volatile (4:21:19)
    static void visibility() throws InterruptedException
    {
        Thread watcher = new Thread(() ->
        {
            while (!flag)
            {
                // keeps checking; volatile makes sure the change is seen
            }
            System.out.println("Watcher saw the flag change");
        });
        watcher.start();
        Thread.sleep(100);
        flag = true;
        watcher.join();
    }

    // 16. Atomic variables (4:48:22)
    static void atomicVariables() throws InterruptedException
    {
        Thread one = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                atomicCounter.incrementAndGet();           // ++ done as one safe step
        });
        Thread two = new Thread(() ->
        {
            for (int i = 0; i < 1000; i++)
                atomicCounter.incrementAndGet();
        });
        one.start();
        two.start();
        one.join();
        two.join();
        System.out.println("Atomic counter: " + atomicCounter.get());   // always 2000
    }

    // 17. Semaphore: acquire, release (5:00:34)
    static void semaphores()
    {
        try (ExecutorService service = Executors.newCachedThreadPool())
        {
            for (int i = 1; i <= 4; i++)
                service.execute(new ScrapeTask(i));
        }
    }

    // 18. ForkJoinPool and RecursiveTask: fork, join, compute, invoke (5:19:37)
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
