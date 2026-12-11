// Syntax cheat sheet 1.3 (Sat 12 Dec 2026): Set and Map to records, then the threads course up to the fixed thread pool.
// Only syntax shown in the Telusko video up to 13:32:51 and in the freeCodeCamp threads course up to 1:42:18.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet1_3
{
    static int counter = 0;
    static int counter1 = 0;
    static int counter2 = 0;
    static final Object lock = new Object();
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException
    {
        setAndMap();
        sorting();
        forEachMethod();
        streamApi();
        sortedAndParallel();
        optionalAndReferences();
        varKeyword();
        sealedClasses();
        records();
        creatingThreads();
        joinMethod();
        threadPriority();
        synchronizedMethod();
        synchronizedBlocks();
        waitAndNotify();
        producerConsumer();
        singleThreadExecutor();
        fixedThreadPool();
        daemonThreads();                                   // kept last: the JVM stops the daemon when main ends
    }

    // 1. Set and Map: HashSet, TreeSet, Iterator, HashMap, Hashtable (11:18:20)
    static void setAndMap()
    {
        Set<Integer> nums = new HashSet<Integer>();        // no duplicates, no index
        nums.add(62);
        nums.add(24);
        nums.add(82);
        nums.add(24);                                      // ignored: already present
        System.out.println(nums);
        Set<Integer> sorted = new TreeSet<Integer>();      // keeps values in sorted order
        sorted.add(62);
        sorted.add(24);
        sorted.add(82);
        Iterator<Integer> values = sorted.iterator();
        while (values.hasNext())
            System.out.print(values.next() + " ");
        System.out.println();
        Map<String, Integer> students = new HashMap<String, Integer>();   // key and value pairs
        students.put("Navin", 56);
        students.put("Harsh", 23);
        students.put("Harsh", 92);                         // same key: old value replaced
        System.out.println(students.get("Harsh"));
        for (String key : students.keySet())
            System.out.println(key + " : " + students.get(key));
        Map<String, Integer> marks = new Hashtable<String, Integer>();    // synchronized version of HashMap
        marks.put("Kiran", 67);
        System.out.println(marks);
    }

    // 2. Sorting: Collections.sort, Comparator, Comparable (11:33:25)
    static void sorting()
    {
        List<Integer> nums = new ArrayList<Integer>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);
        Collections.sort(nums);                            // natural order
        System.out.println(nums);
        Comparator<Integer> com = new Comparator<Integer>()
        {
            public int compare(Integer i, Integer j)
            {
                if (i % 10 > j % 10)
                    return 1;                              // 1 means swap the two values
                else
                    return -1;
            }
        };
        Collections.sort(nums, com);                       // sorted by last digit
        System.out.println(nums);
        List<Student> studs = new ArrayList<Student>();
        studs.add(new Student(21, "Navin"));
        studs.add(new Student(12, "John"));
        studs.add(new Student(18, "Parul"));
        Collections.sort(studs);                           // uses Student.compareTo()
        System.out.println(studs);
        Comparator<Student> byAgeDescending = (i, j) -> i.age < j.age ? 1 : -1;   // lambda comparator
        Collections.sort(studs, byAgeDescending);
        System.out.println(studs.get(0));
    }

    // 3. forEach method (11:48:15)
    static void forEachMethod()
    {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);   // list straight from values
        nums.forEach(n -> System.out.print(n + " "));     // lambda runs once for every element
        System.out.println();
    }

    // 4. Stream API: filter, map, reduce (11:59:50)
    static void streamApi()
    {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);
        Stream<Integer> s1 = nums.stream();                // a stream can be used only once
        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);   // keeps even numbers
        Stream<Integer> s3 = s2.map(n -> n * 2);           // doubles each number
        int result = s3.reduce(0, (c, e) -> c + e);        // adds all, starting from 0
        System.out.println(result);
        int oddSum = nums.stream().filter(n -> n % 2 == 1).map(n -> n * 2).reduce(0, (c, e) -> c + e);
        System.out.println(oddSum);
    }

    // 5. sorted and parallel streams (12:16:50)
    static void sortedAndParallel()
    {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);
        Stream<Integer> sortedValues = nums.stream().filter(n -> n % 2 == 0).sorted();
        sortedValues.forEach(n -> System.out.print(n + " "));
        System.out.println();
        int size = 10000;
        List<Integer> values = new ArrayList<Integer>();
        Random ran = new Random();
        for (int i = 1; i <= size; i++)
            values.add(ran.nextInt(100));                  // random number 0 to 99
        long startSeq = System.currentTimeMillis();
        int sum1 = values.stream().map(i -> i * 2).mapToInt(i -> i).sum();
        long endSeq = System.currentTimeMillis();
        long startPara = System.currentTimeMillis();
        int sum2 = values.parallelStream().map(i -> i * 2).mapToInt(i -> i).sum();   // work split across threads
        long endPara = System.currentTimeMillis();
        System.out.println(sum1 + " " + sum2 + " | seq " + (endSeq - startSeq) + " ms, parallel " + (endPara - startPara) + " ms");
    }

    // 6. Optional, method reference, constructor reference (12:32:15)
    static void optionalAndReferences()
    {
        List<String> names = Arrays.asList("Navin", "Laxmi", "John", "Kishor");
        Optional<String> name = names.stream().filter(str -> str.contains("x")).findFirst();
        System.out.println(name.orElse("Not found"));      // default value when nothing matches
        List<String> upperNames = names.stream().map(String::toUpperCase).toList();   // method reference
        upperNames.forEach(System.out::println);
        List<Student> studs = names.stream().map(Student::new).toList();             // constructor reference
        System.out.println(studs);
    }

    // 7. var: type taken from the value (12:49:28)
    static void varKeyword()
    {
        var num = 8;                                       // int
        var nums = new int[5];                             // local variables only, and a value is required
        var text = "Java";
        System.out.println(num + " " + nums.length + " " + text);
    }

    // 8. Sealed classes: sealed, permits, final, non-sealed (12:59:19)
    static void sealedClasses()
    {
        Vehicle v = new SportsBike();                      // allowed because Bike is non-sealed
        v.show();
        // class Truck extends Vehicle  is an error: Truck is not in the permits list
    }

    // 9. Records (13:09:24)
    static void records()
    {
        Alien a1 = new Alien(1, "Navin");
        Alien a2 = new Alien(1, "Navin");
        System.out.println(a1);                            // toString() is made by itself
        System.out.println(a1.name() + " " + a1.equals(a2));   // getters are id() and name()
        try
        {
            Alien a3 = new Alien(0, "Zero");
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e);
        }
    }

    // 10. Creating threads: Runnable, Thread, lambda (0:17:27, threads course)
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

    // 11. join: wait for a thread to finish (0:25:46)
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

    // 12. Daemon threads (0:33:35)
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

    // 13. Thread priority and name (0:39:12)
    static void threadPriority() throws InterruptedException
    {
        System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority());
        Thread one = new Thread(() -> System.out.println(Thread.currentThread().getName() + " says hi"));
        one.setPriority(Thread.MAX_PRIORITY);              // 10; only a hint to the scheduler
        one.start();
        one.join();
    }

    // 14. synchronized method (0:43:51)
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

    // 15. synchronized blocks with separate locks (0:54:09)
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

    // 16. wait and notify (1:05:35)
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

    // 17. Producer and consumer with wait and notify (1:14:58)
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

    // 18. ExecutorService: single thread executor (1:30:20)
    static void singleThreadExecutor()
    {
        try (ExecutorService service = Executors.newSingleThreadExecutor())   // closed by itself after the tasks
        {
            for (int i = 0; i < 3; i++)
                service.execute(new Task(i));              // tasks run one after another on one thread
        }
        // without try-with-resources: call service.shutdown(); when done
    }

    // 19. Fixed thread pool (1:36:32)
    static void fixedThreadPool()
    {
        try (ExecutorService service = Executors.newFixedThreadPool(2))   // 2 threads share all the tasks
        {
            for (int i = 0; i < 5; i++)
                service.execute(new Task(i));
        }
    }

    static class Student implements Comparable<Student>
    {
        int age;
        String name;

        public Student(int age, String name)
        {
            this.age = age;
            this.name = name;
        }

        public Student(String name)
        {
            this.name = name;                              // used by Student::new
        }

        public String toString()
        {
            return "Student [age=" + age + ", name=" + name + "]";
        }

        public int compareTo(Student that)
        {
            if (this.age > that.age)
                return 1;
            else
                return -1;
        }
    }

    static sealed class Vehicle permits Car, Bike
    {
        void show()
        {
            System.out.println("in Vehicle");
        }
    }

    static final class Car extends Vehicle                 // final: no child class allowed
    {
    }

    static non-sealed class Bike extends Vehicle           // non-sealed: open again for any child class
    {
        void show()
        {
            System.out.println("in Bike");
        }
    }

    static class SportsBike extends Bike
    {
    }

    record Alien(int id, String name)
    {
        public Alien                                       // compact constructor: checks the values
        {
            if (id == 0)
                throw new IllegalArgumentException("id cannot be zero");
        }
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
