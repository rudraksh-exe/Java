// Syntax cheat sheet 1.3 (Sun 13 Dec 2026): Enums, Annotations, Functional interfaces, Lambda expressions, Types of interfaces.
// Only syntax shown in the video segments of the day: Telusko 8:27:11–9:10:41.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet1_3
{
    public static void main(String[] args) throws Exception
    {
        enums();
        annotations();
        lambda();
    }

    // 1. Enums: ordinal, values, if, switch, constructor (8:27:11)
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

    // 2. Annotations (8:45:45)
    static void annotations()
    {
        new B().show1();                                   // B.show1() is marked @Override
    }

    // 3. Functional interface and lambda expressions (8:53:14)
    static void lambda()
    {
        Greet g = name -> System.out.println("Hello " + name);   // one abstract method, so a lambda fits
        g.say("Rudraksh");
        Adder a = (i, j) -> i + j;                         // returns the value by itself
        System.out.println(a.add(5, 4));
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
}
