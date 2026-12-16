// Syntax cheat sheet 2.3 (Thu 17 Dec 2026): Collection API, List and ArrayList, Set and Map, Sorting: Comparator and Comparable, forEach and why the Stream API.
// Only syntax shown in the video segments of the day: Telusko: Complete Java Development: Spring Boot, Microservices, Spring AI from 11:05:55 till 12:05:01.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_3
{
    public static void main(String[] args) throws Exception
    {
        collections();
    }

    // 1. Collection API, List, ArrayList, generics (11:05:55)
    static void collections()
    {
        List<Integer> nums = new ArrayList<Integer>();     // <Integer>: only integers allowed
        nums.add(6);
        nums.add(5);
        nums.add(8);
        for (int n : nums)
            System.out.print(n + " ");
        System.out.println("| get(1) = " + nums.get(1) + ", indexOf(8) = " + nums.indexOf(8));
    }
}
