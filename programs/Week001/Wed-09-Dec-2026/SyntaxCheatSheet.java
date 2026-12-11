// Syntax cheat sheet: Wed 09 Dec 2026 (Java core: classes to lambdas). Run main to see every demo.
import java.util.*;
import java.util.function.*;

public class SyntaxCheatSheet
{
    public static void main(String[] args)
    {
        classesAndMethods();
        arrays();
        strings();
        staticAndEncapsulation();
        inheritance();
        polymorphism();
        objectClassAndWrappers();
        abstractInnerInterfaces();
        enumsAnnotationsLambdas();
    }

    // 1. Classes, objects, methods, overloading, stack and heap
    static void classesAndMethods()
    {
        Calculator c = new Calculator();           // c (reference) on stack, object on heap
        System.out.println(c.add(2, 3));           // 5
        System.out.println(c.add(2, 3, 4));        // 9 -> overloading by parameter count
        System.out.println(c.add(2.5, 1.5));       // 4.0 -> overloading by parameter type
    }

    // 2. Arrays: 1D, 2D, jagged, 3D, array of objects, enhanced for
    static void arrays()
    {
        int[] marks = {70, 85, 90};                        // 1D with values
        int[] empty = new int[5];                          // 1D, all zeros
        int[][] matrix = {{1, 2}, {3, 4}};                 // 2D
        int[][] jagged = new int[3][];                     // jagged: rows of different length
        jagged[0] = new int[1]; jagged[1] = new int[3]; jagged[2] = new int[2];
        int[][][] cube = new int[2][3][4];                 // 3D
        Laptop[] laptops = {new Laptop("Dell", 16), new Laptop("HP", 8)};   // array of objects
        for (int m : marks) System.out.print(m + " ");     // enhanced for
        System.out.println("| length=" + marks.length + " rows=" + matrix.length + " cube=" + cube[0][0].length + " empty[0]=" + empty[0] + " jaggedRow1=" + jagged[1].length);
        System.out.println(Arrays.toString(marks) + " " + Arrays.deepToString(matrix) + " " + laptops[0]);
    }

    // 3. String (immutable), StringBuffer (thread-safe), StringBuilder (fast)
    static void strings()
    {
        String s = "Hello";
        String t = s.concat(" World");                     // s unchanged, new object returned
        System.out.println(t.length() + " " + t.charAt(0) + " " + t.substring(6) + " " + t.toUpperCase() + " " + t.contains("World"));
        System.out.println("java".equals("Java") + " " + "java".equalsIgnoreCase("Java"));   // compare text with equals, not ==
        StringBuilder sb = new StringBuilder("abc");
        sb.append("def").insert(0, "X").reverse();          // methods change the same object
        StringBuffer sbf = new StringBuffer("safe");
        sbf.append("!");
        System.out.println(sb + " " + sbf);
    }

    // 4. Static variable/method/block, encapsulation, getters/setters, this, constructors
    static void staticAndEncapsulation()
    {
        Student.showCollege();                             // static method: call with class name
        Student a = new Student(1, "Rudraksh");            // parameterised constructor
        Student b = new Student();                         // default constructor
        b.setName("Aman");                                 // setter
        System.out.println(a.getName() + " " + b.getName() + " count=" + Student.count);
    }

    // 5. Naming, anonymous object, inheritance, super, overriding
    static void inheritance()
    {
        new Calculator().add(1, 1);                        // anonymous object: used once, no name
        Dog d = new Dog("Tommy");                          // constructor calls super(name)
        d.sound();                                         // overridden method
        d.describe();                                      // inherited method
    }

    // 6. Packages, access modifiers, polymorphism, dynamic method dispatch
    static void polymorphism()
    {
        // access: private (class) < default (package) < protected (package + child) < public (everywhere)
        Animal a = new Dog("Rex");                         // parent reference, child object
        a.sound();                                         // Dog's sound(): chosen at runtime = dynamic method dispatch
        Animal[] zoo = {new Dog("A"), new Cat("B")};
        for (Animal x : zoo) x.sound();
    }

    // 7. final, Object class methods, upcasting/downcasting, wrapper classes
    static void objectClassAndWrappers()
    {
        final int MAX = 10;                                // final variable: cannot change
        Laptop l1 = new Laptop("Dell", 16), l2 = new Laptop("Dell", 16);
        System.out.println(l1 + " equals=" + l1.equals(l2) + " sameHash=" + (l1.hashCode() == l2.hashCode()) + " max=" + MAX);
        Animal up = new Cat("Kitty");                      // upcasting (automatic)
        if (up instanceof Cat c) c.purr();                 // downcasting with pattern matching
        Integer boxed = 5;                                 // autoboxing int -> Integer
        int unboxed = boxed;                               // unboxing
        int parsed = Integer.parseInt("42");               // String -> int
        System.out.println(boxed + unboxed + parsed + " " + Integer.MAX_VALUE + " " + Double.valueOf("3.5"));
    }

    // 8. Abstract class, inner class, anonymous inner class, interface
    static void abstractInnerInterfaces()
    {
        Shape s = new Square(4);                           // cannot do new Shape()
        System.out.println("area=" + s.area());
        Outer.Inner in = new Outer().new Inner();          // inner (non-static) class
        in.show();
        Outer.Nested n = new Outer.Nested();               // static nested class
        n.show();
        Printer p = new Printer()                          // anonymous inner class
        {
            public void print(String doc)
            {
                System.out.println("Anonymous printing " + doc);
            }
        };
        p.print("notes.pdf");
        AllInOne m = new AllInOne();                       // implements two interfaces
        m.print("cv.pdf");
        m.scan();
    }

    // 9. Enums, annotations, functional interfaces, lambdas
    static void enumsAnnotationsLambdas()
    {
        Day today = Day.WED;
        System.out.println(today + " " + today.ordinal() + " weekend=" + today.isWeekend() + " all=" + Arrays.toString(Day.values()));
        switch (today)
        {
            case SAT, SUN -> System.out.println("Holiday");
            default -> System.out.println("Study day");
        }
        Operation add = (a, b) -> a + b;                   // lambda for your own functional interface
        Operation max = (a, b) -> a > b ? a : b;
        System.out.println(add.apply(12, 5) + " " + max.apply(12, 5));
        Function<Integer, Integer> square = x -> x * x;    // built-in functional interfaces
        Predicate<String> isLong = str -> str.length() > 5;
        Supplier<String> hello = () -> "hi";
        Consumer<String> printer = System.out::println;    // method reference
        printer.accept(square.apply(6) + " " + isLong.test("Mumbai") + " " + hello.get());
    }
}

class Calculator
{
    int add(int a, int b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
    double add(double a, double b) { return a + b; }
}

class Student
{
    static String college;                                 // one copy shared by all objects
    static int count;
    private int rollNo;                                    // private = encapsulation
    private String name;

    static
    {
        college = "ABC Polytechnic";                       // static block: runs once when class loads
    }

    Student()
    {
        this(0, "Unknown");                                // this(...) calls the other constructor
    }

    Student(int rollNo, String name)
    {
        this.rollNo = rollNo;                              // this.field = parameter
        this.name = name;
        count++;
    }

    static void showCollege() { System.out.println("College: " + college); }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

class Animal
{
    protected String name;
    Animal(String name) { this.name = name; }
    void sound() { System.out.println("Some sound"); }
    void describe() { System.out.println("I am " + name); }
}

class Dog extends Animal
{
    Dog(String name) { super(name); }                      // super(...) calls parent constructor
    @Override
    void sound() { super.sound(); System.out.println(name + " says Bark"); }   // super.method() calls parent version
}

class Cat extends Animal
{
    Cat(String name) { super(name); }
    @Override
    void sound() { System.out.println(name + " says Meow"); }
    void purr() { System.out.println(name + " purrs"); }
}

class Laptop
{
    private final String brand;                            // final field: set once in constructor
    private final int ram;
    Laptop(String brand, int ram) { this.brand = brand; this.ram = ram; }

    @Override
    public String toString() { return "Laptop[" + brand + ", " + ram + "GB]"; }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (!(o instanceof Laptop l)) return false;
        return ram == l.ram && brand.equals(l.brand);
    }

    @Override
    public int hashCode() { return Objects.hash(brand, ram); }
}

abstract class Shape
{
    abstract double area();                                // no body: child must implement
}

class Square extends Shape
{
    private final double side;
    Square(double side) { this.side = side; }
    double area() { return side * side; }
}

class Outer
{
    private int x = 7;
    class Inner { void show() { System.out.println("Inner sees x=" + x); } }
    static class Nested { void show() { System.out.println("Static nested class"); } }
}

interface Printer { void print(String doc); }
interface Scanner2 { void scan(); }

class AllInOne implements Printer, Scanner2
{
    public void print(String doc) { System.out.println("Printing " + doc); }
    public void scan() { System.out.println("Scanning"); }
}

enum Day
{
    MON, TUE, WED, THU, FRI, SAT, SUN;
    boolean isWeekend() { return this == SAT || this == SUN; }
}

@FunctionalInterface
interface Operation { int apply(int a, int b); }
