// Syntax cheat sheet: Thu 10 Dec 2026 (exceptions, input, threads, collections, streams, modern Java).
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class SyntaxCheatSheet
{
    public static void main(String[] args) throws Exception
    {
        exceptions();
        userInput();
        threads();
        collections();
        streams();
        modernJava();
    }

    // 1. try-catch, multiple catch, finally, throw, throws, custom exception
    static void exceptions()
    {
        try
        {
            int[] a = new int[2];
            a[5] = 10 / 2;                                   // ArrayIndexOutOfBoundsException
        }
        catch (ArithmeticException e)                        // specific catch first
        {
            System.out.println("Math error: " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException | NullPointerException e)   // multi-catch
        {
            System.out.println("Caught: " + e);
        }
        finally
        {
            System.out.println("finally always runs");
        }
        // hierarchy: Throwable -> Error | Exception -> RuntimeException (unchecked) | IOException etc. (checked)
        try
        {
            withdraw(500, 800);
        }
        catch (InsufficientBalanceException e)
        {
            System.out.println("Custom: " + e.getMessage());
        }
    }

    static void withdraw(double balance, double amount) throws InsufficientBalanceException   // throws: caller must handle
    {
        if (amount > balance) throw new InsufficientBalanceException("Balance " + balance + ", asked " + amount);   // throw: raise it
    }

    // 2. Scanner, BufferedReader, try-with-resources
    static void userInput() throws IOException
    {
        String fakeInput = "Rudraksh 19\n3.5\nhello world\n";
        try (Scanner sc = new Scanner(new StringReader(fakeInput)))   // use new Scanner(System.in) for keyboard
        {
            String name = sc.next();                          // one word
            int age = sc.nextInt();
            double gpa = sc.nextDouble();
            sc.nextLine();                                    // eat leftover newline after nextInt/nextDouble
            String line = sc.nextLine();                      // whole line
            System.out.println(name + " " + age + " " + gpa + " " + line);
        }                                                     // sc closed automatically here
        try (BufferedReader br = new BufferedReader(new StringReader("42\n")))   // new InputStreamReader(System.in) for keyboard
        {
            int n = Integer.parseInt(br.readLine());          // BufferedReader reads Strings only
            System.out.println("BufferedReader read " + n);
        }
    }

    // 3. Threads: extends Thread, Runnable lambda, priority, sleep, join, race condition, states
    static void threads() throws InterruptedException
    {
        Thread t1 = new MyThread();                           // way 1: extend Thread
        Thread t2 = new Thread(() -> System.out.println("Runnable lambda on " + Thread.currentThread().getName()));   // way 2: Runnable
        t1.setPriority(Thread.MAX_PRIORITY);                  // 1 to 10, only a hint to the OS
        System.out.println("state before start: " + t1.getState());   // NEW
        t1.start();                                           // start(), never run() directly
        t2.start();
        t1.join();                                            // wait for t1 to finish
        t2.join();
        System.out.println("state after join: " + t1.getState());     // TERMINATED
        Counter c = new Counter();
        Runnable task = () -> { for (int i = 0; i < 10000; i++) c.increment(); };
        Thread a = new Thread(task), b = new Thread(task);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("count = " + c.count);              // 20000 only because increment is synchronized
        Thread.sleep(100);                                    // pause current thread 100 ms
    }

    // 4. List, Set, Map, Comparable vs Comparator
    static void collections()
    {
        List<String> list = new ArrayList<>(List.of("banana", "apple", "cherry"));
        list.add("apple"); list.remove("banana"); list.set(0, "mango");
        System.out.println(list + " size=" + list.size() + " get(1)=" + list.get(1) + " has apple=" + list.contains("apple"));
        Set<String> set = new HashSet<>(list);                // no duplicates, no order
        Set<String> sorted = new TreeSet<>(list);             // sorted, no duplicates
        System.out.println(set + " " + sorted);
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Ravi", 80); marks.put("Asha", 92); marks.put("Ravi", 85);   // same key replaces value
        marks.getOrDefault("Zoya", 0);
        for (Map.Entry<String, Integer> e : marks.entrySet()) System.out.print(e.getKey() + "=" + e.getValue() + " ");
        System.out.println();
        List<Student> st = new ArrayList<>(List.of(new Student(3, "Neha", 90), new Student(1, "Zara", 80), new Student(2, "Amit", 70)));
        Collections.sort(st);                                 // Comparable: natural order (rollNo)
        System.out.println(st);
        st.sort(Comparator.comparing(Student::name));          // Comparator: by name
        System.out.println(st);
        st.sort(Comparator.comparingInt(Student::marks).reversed());   // by marks, highest first
        System.out.println(st);
    }

    // 5. Streams: forEach, map, filter, reduce, sorted, parallel, Optional
    static void streams()
    {
        List<Integer> nums = List.of(5, 3, 8, 1, 9, 2);
        nums.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " "));
        System.out.println();
        List<Integer> doubled = nums.stream().map(n -> n * 2).sorted().collect(Collectors.toList());
        int sum = nums.stream().reduce(0, (a, b) -> a + b);
        int parallelSum = nums.parallelStream().mapToInt(Integer::intValue).sum();
        System.out.println(doubled + " sum=" + sum + " parallel=" + parallelSum);
        Optional<Integer> firstBig = nums.stream().filter(n -> n > 7).findFirst();
        System.out.println(firstBig.isPresent() + " " + firstBig.get() + " " + nums.stream().filter(n -> n > 100).findFirst().orElse(-1));
    }

    // 6. var, sealed classes, records
    static void modernJava()
    {
        var name = "Java 21";                                 // var: type inferred, local variables only
        var list = new ArrayList<String>();
        list.add(name);
        Shape[] shapes = {new Circle(1), new Square(2)};
        for (Shape s : shapes)
        {
            String info = switch (s)                          // pattern matching switch on sealed types
            {
                case Circle c -> "Circle r=" + c.radius() + " area=" + String.format("%.2f", c.area());
                case Square q -> "Square side=" + q.side() + " area=" + q.area();
            };
            System.out.println(info);
        }
        System.out.println(new Circle(1).equals(new Circle(1)) + " " + list);   // records give equals, hashCode, toString for free
    }
}

class InsufficientBalanceException extends Exception          // extends Exception = checked
{
    InsufficientBalanceException(String msg) { super(msg); }
}

class MyThread extends Thread
{
    @Override
    public void run() { System.out.println("MyThread running"); }
}

class Counter
{
    int count;
    synchronized void increment() { count++; }                // one thread at a time
}

record Student(int rollNo, String name, int marks) implements Comparable<Student>
{
    public int compareTo(Student o) { return Integer.compare(rollNo, o.rollNo); }
}

sealed interface Shape permits Circle, Square { double area(); }
record Circle(double radius) implements Shape { public double area() { return Math.PI * radius * radius; } }
record Square(double side) implements Shape { public double area() { return side * side; } }
