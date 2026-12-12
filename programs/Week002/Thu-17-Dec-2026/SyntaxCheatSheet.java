// Syntax cheat sheet 2.4 (Thu 17 Dec 2026): sorted and parallel streams, Optional, method and constructor references.
// Only syntax shown in the video segments of the day: Telusko 12:16:50–12:49:28.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_4
{
    public static void main(String[] args) throws InterruptedException
    {
        sortedAndParallel();
        optionalAndReferences();
    }

    // 1. sorted and parallel streams (12:16:50)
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

    // 2. Optional, method reference, constructor reference (12:32:15)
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
}
