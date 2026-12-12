// Syntax cheat sheet 2.2 (Tue 15 Dec 2026): Collection API, List and ArrayList, Set and Map.
// Only syntax shown in the video segments of the day: Telusko 11:00:10–11:33:25.
import java.io.*;
import java.util.*;

class SyntaxCheatSheet2_2
{
    public static void main(String[] args) throws Exception
    {
        collections();
    }

    // 1. Collection API, List, ArrayList, generics (11:00:10)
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
