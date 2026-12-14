// Syntax cheat sheet 1.1 (Thu 10 Dec 2026): methods to Object class. Only syntax shown in the Telusko video up to 7:22:48.
class SyntaxCheatSheet1_1
{
    public static void main(String[] args)
    {
        methodsAndOverloading();
        stackAndHeap();
        arrays();
        arrayOfObjects();
        strings();
        stringBuffer();
        encapsulationAndThis();
        constructors();
        staticMembers();
        anonymousObject();
        inheritance();
        thisAndSuper();
        overriding();
        accessModifiers();
        dynamicMethodDispatch();
        finalKeyword();
        objectClass();
    }

    // 1. Methods and method overloading (3:18:00)
    static void methodsAndOverloading()
    {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));                // 5: add(int, int)
        System.out.println(calc.add(2, 3, 4));             // 9: add(int, int, int)
        System.out.println(calc.add(2.5, 1.5));            // 4.0: add(double, double)
    }

    // 2. Stack and heap (3:33:27)
    static void stackAndHeap()
    {
        Calculator c1 = new Calculator();                  // c1 lives on the stack, the object on the heap
        Calculator c2 = c1;                                // c2 gets the same address
        c2.num = 5;
        System.out.println(c1.num);                        // 5: both point to one object
    }

    // 3. Arrays: create, length, 2D, enhanced for, jagged, 3D (3:45:38)
    static void arrays()
    {
        int nums[] = {3, 7, 2, 4};                         // values given directly
        int nums2[] = new int[4];                          // 4 zeros
        nums2[0] = 9;
        for (int i = 0; i < nums.length; i++)
            System.out.print(nums[i] + " ");
        System.out.println(nums2[0]);
        int marks[][] = new int[3][4];                     // 3 rows, 4 columns
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 4; j++)
                marks[i][j] = (int) (Math.random() * 10);  // random 0 to 9
        for (int row[] : marks)
        {
            for (int m : row)
                System.out.print(m + " ");
            System.out.println();
        }
        int jagged[][] = new int[3][];                     // rows of different sizes
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        System.out.println(jagged.length + " rows, row 1 has " + jagged[1].length);
        int cube[][][] = new int[3][4][5];                 // 3D array
        System.out.println(cube[0][0].length);             // 5
    }

    // 4. Array of objects and enhanced for loop (4:12:53)
    static void arrayOfObjects()
    {
        Student s1 = new Student();
        s1.rollNo = 1;
        s1.name = "Navin";
        s1.marks = 88;
        Student s2 = new Student();
        s2.rollNo = 2;
        s2.name = "Harsh";
        s2.marks = 67;
        Student students[] = new Student[2];               // 2 empty references
        students[0] = s1;
        students[1] = s2;
        for (Student s : students)
            System.out.println(s.name + " : " + s.marks);
    }

    // 5. Strings and the string pool (4:29:39)
    static void strings()
    {
        String name = new String("Navin");                 // String is a class
        String city = "Thane";                             // the usual way
        System.out.println(name.charAt(1));                // a
        System.out.println(name.concat(" Reddy"));         // Navin Reddy
        System.out.println("hello " + name + " " + name.length() + " " + name.hashCode());
        String s1 = "Java";
        String s2 = "Java";
        System.out.println(s1 == s2);                      // true: one object in the string constant pool
        city = city + " West";                             // new object, the old one is not changed
        System.out.println(city);
    }

    // 6. StringBuffer and StringBuilder (4:41:20)
    static void stringBuffer()
    {
        StringBuffer sb = new StringBuffer("Navin");
        System.out.println(sb.capacity() + " " + sb.length());   // 21 5
        sb.append(" Reddy");
        sb.deleteCharAt(2);
        sb.insert(0, "Java ");
        String str = sb.toString();
        System.out.println(str + " | " + sb.substring(0, 4));
        StringBuilder sbl = new StringBuilder("fast");     // same methods, not thread safe
        sbl.append("er");
        System.out.println(sbl);
    }

    // 7. Encapsulation, getters and setters, this keyword (4:48:50)
    static void encapsulationAndThis()
    {
        Human h = new Human();
        h.setAge(30);
        h.setName("Navin");
        System.out.println(h.getName() + " " + h.getAge());
    }

    // 8. Constructors: default and parameterized (5:11:11)
    static void constructors()
    {
        Human a = new Human();                             // default constructor
        Human b = new Human(21, "Rudraksh");               // parameterized constructor
        System.out.println(a.getName() + " " + b.getName() + " " + b.getAge());
    }

    // 9. static variable, static method, static block (5:23:26)
    static void staticMembers()
    {
        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 1500;
        Mobile.name = "SmartPhone";                        // one copy for all objects
        m1.show();
        Mobile.show1(m1);                                  // static method: call with the class name
    }

    // 10. Naming conventions and anonymous objects (5:41:43)
    static void anonymousObject()
    {
        new Mobile().show();                               // object without a reference: used once
        // classes: Calculator, methods and variables: showMarks, constants: MAX_SIZE
    }

    // 11. Inheritance: single and multilevel (5:52:22)
    static void inheritance()
    {
        VeryAdvCalc obj = new VeryAdvCalc();
        System.out.println(obj.add(4, 5) + " " + obj.multi(4, 5) + " " + obj.power(2, 3));
        // class A extends B, C is not allowed: no multiple inheritance with classes
    }

    // 12. this() and super() (6:15:28)
    static void thisAndSuper()
    {
        B obj = new B(5);                                  // prints: in A, in B, in B int
    }

    // 13. Method overriding (6:26:56)
    static void overriding()
    {
        B obj = new B();
        obj.show();                                        // B's show() runs
    }

    // 14. Packages and access modifiers (6:34:11)
    static void accessModifiers()
    {
        Account acc = new Account();
        System.out.println(acc.bank + " " + acc.branch + " " + acc.ifsc + " " + acc.getBalance());
        // package tools;  on line 1 puts a class in folder tools;  import tools.Calc;  uses it
    }

    // 15. Polymorphism and dynamic method dispatch (6:54:22)
    static void dynamicMethodDispatch()
    {
        A obj = new A();
        obj.show();
        obj = new B();                                     // parent reference, child object
        obj.show();
        obj = new C();
        obj.show();
    }

    // 16. final variable, method and class (7:05:33)
    static void finalKeyword()
    {
        final int num = 8;                                 // can't be changed
        System.out.println(num);
        // final class: can't be extended;  final method: can't be overridden
    }

    // 17. Object class: toString, equals, hashCode (7:11:33)
    static void objectClass()
    {
        Laptop l1 = new Laptop();
        l1.model = "Lenovo Yoga";
        l1.price = 1000;
        Laptop l2 = new Laptop();
        l2.model = "Lenovo Yoga";
        l2.price = 1000;
        System.out.println(l1);                            // calls toString()
        System.out.println(l1.equals(l2) + " " + (l1 == l2));   // true false
        System.out.println(l1.hashCode() == l2.hashCode());     // true
    }

    static class Calculator
    {
        int num;

        int add(int n1, int n2)
        {
            return n1 + n2;
        }

        int add(int n1, int n2, int n3)
        {
            return n1 + n2 + n3;
        }

        double add(double n1, double n2)
        {
            return n1 + n2;
        }
    }

    static class Student
    {
        int rollNo;
        String name;
        int marks;
    }

    static class Human
    {
        private int age;
        private String name;

        public Human()
        {
            age = 12;
            name = "John";
        }

        public Human(int age, String name)
        {
            this.age = age;
            this.name = name;
        }

        public int getAge()
        {
            return age;
        }

        public void setAge(int age)
        {
            this.age = age;
        }

        public String getName()
        {
            return name;
        }

        public void setName(String name)
        {
            this.name = name;
        }
    }

    static class Mobile
    {
        String brand;
        int price;
        static String name;

        static
        {
            name = "Phone";                                // runs once when the class loads
            System.out.println("in static block");
        }

        void show()
        {
            System.out.println(brand + " : " + price + " : " + name);
        }

        static void show1(Mobile obj)
        {
            System.out.println("in static method: " + obj.brand);
        }
    }

    static class Calc
    {
        int add(int n1, int n2)
        {
            return n1 + n2;
        }
    }

    static class AdvCalc extends Calc
    {
        int multi(int n1, int n2)
        {
            return n1 * n2;
        }
    }

    static class VeryAdvCalc extends AdvCalc
    {
        double power(int n1, int n2)
        {
            return Math.pow(n1, n2);
        }
    }

    static class A
    {
        A()
        {
            super();                                       // calls Object's constructor
            System.out.println("in A");
        }

        A(int n)
        {
            System.out.println("in A int");
        }

        void show()
        {
            System.out.println("in A show");
        }
    }

    static class B extends A
    {
        B()
        {
            super();                                       // first line: parent's constructor
            System.out.println("in B");
        }

        B(int n)
        {
            this();                                        // first line: calls B() of the same class
            System.out.println("in B int");
        }

        void show()
        {
            System.out.println("in B show");
        }
    }

    static class C extends A
    {
        void show()
        {
            System.out.println("in C show");
        }
    }

    static class Account
    {
        public String bank = "SBI";                        // everywhere
        protected String branch = "Thane";                 // same package and child classes
        String ifsc = "SBIN0001";                          // default: same package only
        private double balance = 5000;                     // same class only

        public double getBalance()
        {
            return balance;
        }
    }

    static class Laptop
    {
        String model;
        int price;

        public String toString()
        {
            return model + " : " + price;
        }

        public boolean equals(Laptop that)
        {
            return this.model.equals(that.model) && this.price == that.price;   // compare values, not addresses
        }

        public int hashCode()
        {
            return price;                                  // equal objects must give the same hash code (the IDE can generate both)
        }
    }
}
