// Syntax cheat sheet 2.3 (Thu 17 Dec 2026): Collection API, List and ArrayList, Set and Map, Sorting: Comparator and Comparable, forEach and why the Stream API.
// Only syntax shown in the video segments of the day: Telusko: Complete Java Development: Spring Boot, Microservices, Spring AI from 11:05:55 till 12:05:01.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_3Collections
{
    public static void main(String[] args) throws InterruptedException
    {
        setAndMap();
        sorting();
        forEachMethod();
    }

    // 1. Set and Map: HashSet, TreeSet, Iterator, HashMap, Hashtable (11:20:23)
    static void setAndMap()
    {
        Set<Integer> nums = new HashSet<Integer>();        // no duplicates, no index
        nums.add(62);
        nums.add(24);
        nums.add(82);
        nums.add(24);                                      // ignored: already present
        System.out.println(nums);
        Set<Integer> sorted = new TreeSet<Integer>();      // keeps values in sorted order
        sorted.add(62);
        sorted.add(24);
        sorted.add(82);
        Iterator<Integer> values = sorted.iterator();
        while (values.hasNext())
            System.out.print(values.next() + " ");
        System.out.println();
        Map<String, Integer> students = new HashMap<String, Integer>();   // key and value pairs
        students.put("Navin", 56);
        students.put("Harsh", 23);
        students.put("Harsh", 92);                         // same key: old value replaced
        System.out.println(students.get("Harsh"));
        for (String key : students.keySet())
            System.out.println(key + " : " + students.get(key));
        Map<String, Integer> marks = new Hashtable<String, Integer>();    // synchronized version of HashMap
        marks.put("Kiran", 67);
        System.out.println(marks);
    }

    // 2. Sorting: Collections.sort, Comparator, Comparable (11:37:32)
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

    // 3. forEach method (11:53:15)
    static void forEachMethod()
    {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);   // list straight from values
        nums.forEach(n -> System.out.print(n + " "));     // lambda runs once for every element
        System.out.println();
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
