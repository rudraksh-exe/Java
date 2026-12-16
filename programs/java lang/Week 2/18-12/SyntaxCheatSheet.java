// Syntax cheat sheet 2.4 (Fri 18 Dec 2026): Stream API: filter, map, reduce, sorted, Parallel streams, Optional, method and constructor references, Sealed classes.
// Only syntax shown in the video segments of the day: Telusko: Complete Java Development: Spring Boot, Microservices, Spring AI from 12:05:01 till 13:12:10.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_4
{
    public static void main(String[] args) throws InterruptedException
    {
        streamApi();
        sortedAndParallel();
        optionalAndReferences();
        varKeyword();
        sealedClasses();
    }

    // 1. Stream API: filter, map, reduce (12:05:01)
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

    // 2. sorted and parallel streams (12:25:17)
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

    // 3. Optional, method reference, constructor reference (12:40:32)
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

    // 4. var: type taken from the value (12:46:15)
    static void varKeyword()
    {
        var num = 8;                                       // int
        var nums = new int[5];                             // local variables only, and a value is required
        var text = "Java";
        System.out.println(num + " " + nums.length + " " + text);
    }

    // 5. Sealed classes: sealed, permits, final, non-sealed (12:55:40)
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
