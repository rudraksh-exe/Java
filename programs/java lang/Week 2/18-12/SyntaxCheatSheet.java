// Syntax cheat sheet 2.5 (Fri 18 Dec 2026): Parallel streams, Optional, method and constructor references, Sealed classes, Functions: arguments, defaults, args and kwargs, Recursion.
// Only syntax shown in the video segments of the day: Telusko 12:25:17–13:12:10; Dave Gray 3:05:48–3:37:55.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_5
{
    public static void main(String[] args) throws InterruptedException
    {
        sortedAndParallel();
        optionalAndReferences();
        varKeyword();
        sealedClasses();
    }

    // 1. sorted and parallel streams (12:25:17)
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

    // 2. Optional, method reference, constructor reference (12:40:32)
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

    // 3. var: type taken from the value (12:46:15)
    static void varKeyword()
    {
        var num = 8;                                       // int
        var nums = new int[5];                             // local variables only, and a value is required
        var text = "Java";
        System.out.println(num + " " + nums.length + " " + text);
    }

    // 4. Sealed classes: sealed, permits, final, non-sealed (12:55:40)
    static void sealedClasses()
    {
        Vehicle v = new SportsBike();                      // allowed because Bike is non-sealed
        v.show();
        // class Truck extends Vehicle  is an error: Truck is not in the permits list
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
}
