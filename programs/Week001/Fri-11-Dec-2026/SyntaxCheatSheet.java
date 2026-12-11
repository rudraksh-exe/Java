// Syntax cheat sheet 1.2 (Fri 11 Dec 2026): upcasting to ArrayList. Only syntax shown in the Telusko video up to 11:18:20.
// Run: java SyntaxCheatSheet.java          (add the argument input to also try the keyboard input demo)
import java.io.*;
import java.util.*;

class SyntaxCheatSheet1_2
{
    public static void main(String[] args) throws Exception
    {
        upcastingDowncasting();
        wrapperClasses();
        abstractClass();
        innerClasses();
        anonymousInnerClass();
        interfaces();
        enums();
        annotations();
        lambda();
        exceptions();
        if (args.length > 0)
            userInput();
        threads();
        collections();
    }

    // 1. Upcasting and downcasting (7:22:48)
    static void upcastingDowncasting()
    {
        A obj = new B();                                   // upcasting: done by itself
        obj.show1();
        B obj1 = (B) obj;                                  // downcasting: needs the (B) cast
        obj1.show2();
        double d = 4.5;
        int i = (int) d;                                   // same casting idea with primitives
        System.out.println(i);
    }

    // 2. Wrapper classes: boxing, unboxing, parseInt (7:29:05)
    static void wrapperClasses()
    {
        int num = 7;
        Integer num1 = num;                                // autoboxing: int into an Integer object
        int num2 = num1.intValue();                        // unboxing
        int num3 = num1;                                   // auto-unboxing
        String str = "12";
        int num4 = Integer.parseInt(str);                  // text to int
        System.out.println(num2 + num3 + num4);            // 26
    }

    // 3. Abstract classes (7:37:31)
    static void abstractClass()
    {
        Car car = new WagonR();                            // new Car() is not allowed
        car.drive();
        car.playMusic();
    }

    // 4. Inner classes: member and static (7:50:10)
    static void innerClasses()
    {
        Outer obj = new Outer();
        Outer.Inner in = obj.new Inner();                  // member inner class needs an outer object
        in.config();
        Outer.StaticInner si = new Outer.StaticInner();    // static inner class doesn't
        si.config();
    }

    // 5. Anonymous inner class, also with an abstract class (7:55:30)
    static void anonymousInnerClass()
    {
        A obj = new A()
        {
            public void show1()
            {
                System.out.println("in new show1");        // one-time child class with no name
            }
        };
        obj.show1();
        Shape s = new Shape()
        {
            void draw()
            {
                System.out.println("drawing from an anonymous class");
            }
        };
        s.draw();
    }

    // 6. Interfaces (8:03:37)
    static void interfaces()
    {
        Developer dev = new Developer();
        dev.devApp(new Laptop());                          // works with any Computer
        dev.devApp(new Desktop());
        Printer p = new Machine();                         // one class, many interfaces
        p.print();
        System.out.println(Printer.PAGES);                 // interface variables are final and static
    }

    // 7. Enums: ordinal, values, if, switch, constructor (8:22:56)
    static void enums()
    {
        Status s = Status.Running;
        System.out.println(s + " " + s.ordinal());         // Running 0
        Status ss[] = Status.values();
        for (Status st : ss)
            System.out.print(st + " ");
        System.out.println();
        switch (s)
        {
            case Running:
                System.out.println("All good");
                break;
            case Failed:
                System.out.println("Try again");
                break;
            default:
                System.out.println("Please wait");
        }
        for (Brand b : Brand.values())
            System.out.println(b + " : " + b.getPrice());
    }

    // 8. Annotations (8:40:46)
    static void annotations()
    {
        new B().show1();                                   // B.show1() is marked @Override
    }

    // 9. Functional interface and lambda expressions (8:48:15)
    static void lambda()
    {
        Greet g = name -> System.out.println("Hello " + name);   // one abstract method, so a lambda fits
        g.say("Rudraksh");
        Adder a = (i, j) -> i + j;                         // returns the value by itself
        System.out.println(a.add(5, 4));
    }

    // 10. Exceptions: try-catch, multiple catch, throw, custom, throws (9:06:13)
    static void exceptions()
    {
        int i = 0;
        int nums[] = new int[5];
        try
        {
            int j = 18 / i;
            System.out.println(nums[5]);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Cannot divide by zero " + e);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Stay in your limit " + e);
        }
        catch (Exception e)
        {
            System.out.println("Something went wrong " + e);
        }
        try
        {
            checkAge(15);
        }
        catch (AgeException e)
        {
            System.out.println(e);
        }
    }

    static void checkAge(int age) throws AgeException     // throws: the caller must handle it
    {
        if (age < 18)
            throw new AgeException("Age must be 18 or more");
        System.out.println("Allowed");
    }

    // 11. User input: System.in.read, BufferedReader, Scanner, try-with-resources (9:53:43)
    static void userInput() throws IOException
    {
        System.out.print("Enter a number: ");
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(System.in)))   // closed by itself
        {
            int num = Integer.parseInt(bf.readLine());
            System.out.println(num * 2);
        }
        finally
        {
            System.out.println("finally always runs");
        }
        // Scanner sc = new Scanner(System.in);  int n = sc.nextInt();   reads an int directly
    }

    // 12. Threads: extends Thread, Runnable, lambda, sleep, priority, synchronized, join (10:13:50)
    static void threads() throws InterruptedException
    {
        Hi t1 = new Hi();
        Runnable hello = () ->
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("Hello");
                try
                {
                    Thread.sleep(10);
                }
                catch (InterruptedException e)
                {
                    System.out.println(e);
                }
            }
        };
        Thread t2 = new Thread(hello);
        t2.setPriority(Thread.MAX_PRIORITY);               // 1 to 10, only a suggestion
        t1.start();
        t2.start();
        t1.join();                                         // main waits for t1 and t2
        t2.join();
        Counter c = new Counter();
        Runnable inc = () ->
        {
            for (int i = 1; i <= 1000; i++)
                c.increment();
        };
        Thread a = new Thread(inc);
        Thread b = new Thread(inc);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println(c.count);                       // 2000 because increment() is synchronized
    }

    // 13. Collection API, List, ArrayList, generics (11:00:10)
    static void collections()
    {
        List<Integer> nums = new ArrayList<Integer>();     // <Integer>: only integers allowed
        nums.add(6);
        nums.add(5);
        nums.add(8);
        for (int n : nums)
            System.out.print(n + " ");
        System.out.println("| get(1) = " + nums.get(1) + ", indexOf(8) = " + nums.indexOf(8));
    }

    static class A
    {
        public void show1()
        {
            System.out.println("in A show1");
        }
    }

    static class B extends A
    {
        @Override
        public void show1()
        {
            System.out.println("in B show1");              // @Override: the compiler checks the name and parameters
        }

        public void show2()
        {
            System.out.println("in B show2");
        }
    }

    static abstract class Car
    {
        abstract void drive();                             // no body: the child must write it

        void playMusic()
        {
            System.out.println("play music");
        }
    }

    static class WagonR extends Car
    {
        void drive()
        {
            System.out.println("driving");
        }
    }

    static class Outer
    {
        class Inner
        {
            void config()
            {
                System.out.println("in Inner config");
            }
        }

        static class StaticInner
        {
            void config()
            {
                System.out.println("in StaticInner config");
            }
        }
    }

    static abstract class Shape
    {
        abstract void draw();
    }

    interface Computer
    {
        void code();                                       // public abstract by default
    }

    static class Laptop implements Computer
    {
        public void code()
        {
            System.out.println("code, compile, run on laptop");
        }
    }

    static class Desktop implements Computer
    {
        public void code()
        {
            System.out.println("code faster on desktop");
        }
    }

    static class Developer
    {
        void devApp(Computer lap)
        {
            lap.code();
        }
    }

    interface Printer
    {
        int PAGES = 100;                                   // final and static

        void print();
    }

    interface Copier
    {
        void copy();
    }

    static class Machine implements Printer, Copier
    {
        public void print()
        {
            System.out.println("printing");
        }

        public void copy()
        {
            System.out.println("copying");
        }
    }

    enum Status
    {
        Running, Failed, Pending, Success;
    }

    enum Brand
    {
        Macbook(2000), XPS(2200), Surface;

        private int price;

        private Brand()
        {
            price = 500;                                   // used by Surface
        }

        private Brand(int price)
        {
            this.price = price;
        }

        public int getPrice()
        {
            return price;
        }
    }

    @FunctionalInterface
    interface Greet
    {
        void say(String name);
    }

    interface Adder
    {
        int add(int i, int j);
    }

    static class AgeException extends Exception
    {
        public AgeException(String message)
        {
            super(message);                                // Exception's constructor stores the message
        }
    }

    static class Hi extends Thread
    {
        public void run()
        {
            for (int i = 1; i <= 3; i++)
            {
                System.out.println("Hi");
                try
                {
                    Thread.sleep(10);
                }
                catch (InterruptedException e)
                {
                    System.out.println(e);
                }
            }
        }
    }

    static class Counter
    {
        int count;

        public synchronized void increment()
        {
            count++;
        }
    }
}
