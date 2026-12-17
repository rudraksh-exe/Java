/*
 * P3  |  Thu 17 Dec 2026  |  pause at Telusko 11:53:15, after: Sorting: Comparator and Comparable
 *
 * WAP to sort students by roll number and by marks (highest first) for class Learner using
 * ArrayList, Comparable (compareTo), Comparator (compare) and Collections.sort().
 *
 * Main class: P3
 */

import java.util.*;

class Learner implements Comparable<Learner>
{
    int rollNo;
    String name;
    int marks;

    Learner(int rollNo, String name, int marks)
    {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }


    public int compareTo(Learner l)
    {
        return Integer.compare(this.rollNo, l.rollNo);
    }

    public String toString()
    {
        return rollNo + " " + name + " " + marks;
    }
}

public class P3
{
    public static void main(String[] args)
    {
        ArrayList<Learner> students = new ArrayList<>();

        students.add(new Learner(103, "Rahul", 85));
        students.add(new Learner(101, "Amit", 92));
        students.add(new Learner(104, "Neha", 78));
        students.add(new Learner(102, "Priya", 95));

        Collections.sort(students);

        System.out.println("Sorted by Roll Number:");

        for(Learner l : students)
        {
            System.out.println(l);
        }

        Comparator<Learner> marksComparator =
            (l1, l2) -> Integer.compare(l2.marks, l1.marks);

        Collections.sort(students, marksComparator);

        System.out.println("\nSorted by Marks (Highest First):");

        for(Learner l : students)
        {
            System.out.println(l);
        }
    }
}
