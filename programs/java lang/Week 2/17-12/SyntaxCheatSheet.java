// Syntax cheat sheet 2.4 (Thu 17 Dec 2026): Sorting: Comparator and Comparable, forEach and why the Stream API, Stream API: filter, map, reduce, sorted, Sets, Loops: while, for, range, break, continue.
// Only syntax shown in the video segments of the day: Telusko 11:37:32–12:25:17; Dave Gray 2:32:55–3:05:48.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_4
{
    public static void main(String[] args) throws InterruptedException
    {
        sorting();
        forEachMethod();
        streamApi();
    }

    // 1. Sorting: Collections.sort, Comparator, Comparable (11:37:32)
    static void sorting()
    {
        List<Integer> nums = new ArrayList<Integer>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);
        Collections.sort(nums);                            // natural order
        System.out.println(nums);
        Comparator<Integer> com = new Comparator<Integer>()
        {
            public int compare(Integer i, Integer j)
            {
                if (i % 10 > j % 10)
                    return 1;                              // 1 means swap the two values
                else
                    return -1;
            }
        };
        Collections.sort(nums, com);                       // sorted by last digit
        System.out.println(nums);
        List<Student> studs = new ArrayList<Student>();
        studs.add(new Student(21, "Navin"));
        studs.add(new Student(12, "John"));
        studs.add(new Student(18, "Parul"));
        Collections.sort(studs);                           // uses Student.compareTo()
        System.out.println(studs);
        Comparator<Student> byAgeDescending = (i, j) -> i.age < j.age ? 1 : -1;   // lambda comparator
        Collections.sort(studs, byAgeDescending);
        System.out.println(studs.get(0));
    }

    // 2. forEach method (11:53:15)
    static void forEachMethod()
    {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);   // list straight from values
        nums.forEach(n -> System.out.print(n + " "));     // lambda runs once for every element
        System.out.println();
    }

    // 3. Stream API: filter, map, reduce (12:05:01)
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
