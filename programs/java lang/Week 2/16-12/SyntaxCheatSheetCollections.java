// Syntax cheat sheet 2.3 (Wed 16 Dec 2026): Race condition, synchronized, thread states, Collection API, List and ArrayList, Set and Map, Lists, Tuples, Dictionaries.
// Only syntax shown in the video segments of the day: Telusko 10:47:45–11:37:32; Dave Gray 1:42:15–2:32:55.
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

class SyntaxCheatSheet2_3Collections
{
    public static void main(String[] args) throws InterruptedException
    {
        setAndMap();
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
}
