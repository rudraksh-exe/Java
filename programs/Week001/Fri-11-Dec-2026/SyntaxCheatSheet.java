// Syntax cheat sheet 1.2 (Fri 11 Dec 2026): Upcasting and downcasting, Wrapper classes, Abstract classes, Inner classes, Anonymous inner classes, Interfaces.
// Only syntax shown in the video segments of the day: Telusko 7:22:48–8:22:56.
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
}
