// Syntax cheat sheet 1.3 (Sat 12 Dec 2026): Enums, Annotations, Types of interfaces and functional interfaces, Lambda expressions, Errors, exceptions and try-catch, Multiple catch and exception hierarchy, throw and custom exceptions, throws (ducking exceptions), User input: BufferedReader, Scanner, try-with-resources.
// Only syntax shown in the video segments of the day: Telusko 8:22:56–10:13:50.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet1_3
{
    public static void main(String[] args) throws Exception
    {
        enums();
        annotations();
        lambda();
        exceptions();
        if (args.length > 0)
            userInput();
    }

    // 1. Enums: ordinal, values, if, switch, constructor (8:22:56)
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

    // 2. Annotations (8:40:46)
    static void annotations()
    {
        new B().show1();                                   // B.show1() is marked @Override
    }

    // 3. Functional interface and lambda expressions (8:48:15)
    static void lambda()
    {
        Greet g = name -> System.out.println("Hello " + name);   // one abstract method, so a lambda fits
        g.say("Rudraksh");
        Adder a = (i, j) -> i + j;                         // returns the value by itself
        System.out.println(a.add(5, 4));
    }

    // 4. Exceptions: try-catch, multiple catch, throw, custom, throws (9:06:13)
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

    // 5. User input: System.in.read, BufferedReader, Scanner, try-with-resources (9:53:43)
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
}
