/*
 * P2  |  Thu 17 Dec 2026  |  pause at Telusko 11:37:32, after: Set and Map
 *
 * WAP to store students' marks with their names and print every student and the distinct marks
 * in sorted order using HashMap (put, get, keySet) and a TreeSet with an Iterator.
 *
 * Main class: P2
 */

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class P2
{
    public static void main(String[] args) 
    {
        Map <String , Integer> values = new HashMap<>();
        Set<Integer> distinct = new TreeSet<Integer>();
        values.put("Student1", 99);
        distinct.add(99);
        values.put("Student2", 87);
        distinct.add(97);
        values.put("Student3", 100);
        distinct.add(100);
        values.put("Student4", 87);
        distinct.add(87);
        values.put("Student5", 76);
        distinct.add(76);
         for (String name : values.keySet()) 
            {
            System.out.println(name + " : " + values.get(name));
            }
         
        Iterator<Integer> val = distinct.iterator();
        while (val.hasNext()) 
            {
                System.out.println(val.next());
            }
            
        


    }
}
