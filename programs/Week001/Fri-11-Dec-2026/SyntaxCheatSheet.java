// Syntax cheat sheet: Fri 11 Dec 2026 (multithreading and concurrency utilities).
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class SyntaxCheatSheet
{
    public static void main(String[] args) throws Exception
    {
        creatingThreads();
        daemonAndPriority();
        synchronizedBlock();
        waitNotify();
        executors();
        callableFuture();
        concurrentCollections();
        latchBarrierExchanger();
        locks();
        visibilityAndAtomics();
        System.out.println("Deadlock = two threads each hold one lock and wait for the other; fix: always lock in the same order");
    }

    // 1. Runnable vs Thread, join
    static void creatingThreads() throws InterruptedException
    {
        Thread a = new Thread(new Task("A"));                 // Runnable: class can still extend something else
        Thread b = new Worker("B");                           // extends Thread: no other parent possible
        a.start(); b.start();
        a.join(); b.join();                                   // main waits for both
    }

    // 2. Daemon threads and priority
    static void daemonAndPriority()
    {
        Thread d = new Thread(() -> { while (true) { } });     // infinite background work
        d.setDaemon(true);                                    // JVM exits without waiting for daemon threads
        d.setPriority(Thread.MIN_PRIORITY);
        d.start();
        System.out.println("daemon=" + d.isDaemon() + " priority=" + d.getPriority());
    }

    // 3. synchronized block (lock only the critical part)
    static int shared = 0;
    static final Object LOCK = new Object();
    static void synchronizedBlock() throws InterruptedException
    {
        Runnable r = () -> { for (int i = 0; i < 1000; i++) { synchronized (LOCK) { shared++; } } };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("shared=" + shared);
    }

    // 4. wait and notify (producer-consumer)
    static void waitNotify() throws InterruptedException
    {
        Buffer buf = new Buffer();
        Thread p = new Thread(() -> { for (int i = 1; i <= 3; i++) buf.put(i); });
        Thread c = new Thread(() -> { for (int i = 1; i <= 3; i++) System.out.println("consumed " + buf.take()); });
        p.start(); c.start(); p.join(); c.join();
    }

    // 5. ExecutorService: single, fixed, cached, scheduled
    static void executors() throws Exception
    {
        ExecutorService single = Executors.newSingleThreadExecutor();
        ExecutorService fixed = Executors.newFixedThreadPool(3);      // ideal size: CPU work = cores, IO work = more
        ExecutorService cached = Executors.newCachedThreadPool();
        ScheduledExecutorService sched = Executors.newScheduledThreadPool(1);
        for (int i = 1; i <= 3; i++) { int id = i; fixed.submit(() -> System.out.println("task " + id + " on " + Thread.currentThread().getName())); }
        single.submit(() -> System.out.println("single"));
        cached.submit(() -> System.out.println("cached"));
        sched.schedule(() -> System.out.println("ran after 100 ms"), 100, TimeUnit.MILLISECONDS);
        for (ExecutorService e : List.of(single, fixed, cached, sched)) { e.shutdown(); e.awaitTermination(1, TimeUnit.SECONDS); }
        System.out.println("cores=" + Runtime.getRuntime().availableProcessors());
    }

    // 6. Callable and Future (task that returns a value)
    static void callableFuture() throws Exception
    {
        ExecutorService ex = Executors.newFixedThreadPool(2);
        Callable<Integer> sumTo100 = () -> { int s = 0; for (int i = 1; i <= 100; i++) s += i; return s; };
        Future<Integer> f = ex.submit(sumTo100);
        System.out.println("future result=" + f.get());       // get() blocks until done
        ex.shutdown();
    }

    // 7. Synchronized collections, ConcurrentHashMap, CopyOnWriteArrayList, BlockingQueue
    static void concurrentCollections() throws InterruptedException
    {
        List<Integer> syncList = Collections.synchronizedList(new ArrayList<>());
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.merge("java", 1, Integer::sum);                   // safe counter update
        map.merge("java", 1, Integer::sum);
        CopyOnWriteArrayList<String> cow = new CopyOnWriteArrayList<>(List.of("a", "b"));
        for (String s : cow) cow.add("x");                    // safe: loop sees the old copy
        BlockingQueue<Integer> q = new ArrayBlockingQueue<>(2);
        q.put(1); q.put(2);                                   // put blocks when full
        syncList.add(q.take());                               // take blocks when empty
        System.out.println(syncList + " " + map + " " + cow);
    }

    // 8. CountDownLatch, CyclicBarrier, Exchanger
    static void latchBarrierExchanger() throws Exception
    {
        CountDownLatch latch = new CountDownLatch(3);
        for (int i = 0; i < 3; i++) new Thread(latch::countDown).start();
        latch.await();                                        // wait until count reaches 0
        System.out.println("latch opened");
        CyclicBarrier barrier = new CyclicBarrier(2, () -> System.out.println("both reached barrier"));
        Thread t = new Thread(() -> { try { barrier.await(); } catch (Exception e) { } });
        t.start(); barrier.await(); t.join();
        Exchanger<String> ex = new Exchanger<>();
        Thread other = new Thread(() -> { try { System.out.println("other got " + ex.exchange("from other")); } catch (InterruptedException e) { } });
        other.start();
        System.out.println("main got " + ex.exchange("from main"));
        other.join();
    }

    // 9. ReentrantLock, Condition, ReadWriteLock
    static void locks() throws InterruptedException
    {
        ReentrantLock lock = new ReentrantLock();
        Condition ready = lock.newCondition();
        boolean[] flag = {false};
        Thread waiter = new Thread(() ->
        {
            lock.lock();
            try { while (!flag[0]) ready.await(); System.out.println("condition met"); }
            catch (InterruptedException e) { }
            finally { lock.unlock(); }                        // always unlock in finally
        });
        waiter.start();
        Thread.sleep(50);
        lock.lock();
        try { flag[0] = true; ready.signal(); } finally { lock.unlock(); }
        waiter.join();
        ReadWriteLock rw = new ReentrantReadWriteLock();      // many readers or one writer
        rw.readLock().lock(); rw.readLock().unlock();
        rw.writeLock().lock(); rw.writeLock().unlock();
        System.out.println("tryLock=" + lock.tryLock());
        lock.unlock();
    }

    // 10. volatile (visibility) and atomic variables
    static volatile boolean running = true;                  // volatile: every thread sees the latest value
    static void visibilityAndAtomics() throws InterruptedException
    {
        AtomicInteger count = new AtomicInteger();
        Thread t = new Thread(() -> { while (running) count.incrementAndGet(); });
        t.start();
        Thread.sleep(10);
        running = false;                                      // without volatile the loop might never stop
        t.join();
        System.out.println("atomic count > 0: " + (count.get() > 0));
    }
}

class Task implements Runnable
{
    private final String name;
    Task(String name) { this.name = name; }
    public void run() { System.out.println("Runnable " + name); }
}

class Worker extends Thread
{
    Worker(String name) { super(name); }
    public void run() { System.out.println("Thread " + getName()); }
}

class Buffer
{
    private int value;
    private boolean full;

    synchronized void put(int v)
    {
        while (full) { try { wait(); } catch (InterruptedException e) { } }   // wait releases the lock
        value = v; full = true;
        notify();                                             // wake the consumer
    }

    synchronized int take()
    {
        while (!full) { try { wait(); } catch (InterruptedException e) { } }
        full = false;
        notify();
        return value;
    }
}
