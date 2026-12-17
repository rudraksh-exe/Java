/*
 * P1  |  Thu 17 Dec 2026  |  pause at Telusko 11:20:23, after: Collection API, List and ArrayList
 *
 * WAP to store the marks of 5 students and find the highest marks and its position for an
 * ArrayList<Integer> using add(), get(), indexOf() and an enhanced for loop.
 *
 * Main class: P1
 */

import java.util.ArrayList;
import java.util.List;

public class P1
{
    public static void main(String[] args) 
    {
        
        List<Integer> marks = new ArrayList<Integer>();
        marks.add(98);
        marks.add(87);
        marks.add(99);
        marks.add(88);
        marks.add(99);
        int high = marks.get(0);

        for (int n : marks)
        {
            if(n> high)
            {
                high=n;
            }
        }
        System.out.println("Highest is: "+ high + " At index " + marks.indexOf(high));


    }
}