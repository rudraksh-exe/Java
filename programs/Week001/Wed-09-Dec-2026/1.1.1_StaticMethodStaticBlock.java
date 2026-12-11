/*
 * Wed 09 Dec 2026  |  Topic: Static methods and blocks, encapsulation, getters/setters, this, constructors
 *
 * WAP to display college name and student details for class Student using static variable,
 * static block, static method and constructor.
 */
class college
{
    public static String collegeName="Muchhala Polytechnic";

}
class Student extends college
{
    private int rollNo;
    private double percentage;
    private String name;
    
    Student (int rollNo, String name, double percentage)
    {
        this.rollNo=rollNo;
        this.percentage=percentage;
        this.name=name;
    }
    void show()
    {
        System.out.println("College Name : " + collegeName);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name : " + name);
        System.out.println("Percentage : " + percentage);
    }

}

class main
{
    public static void main (String args[])
    {
        Student s1=new Student(101,"Rohit",78.5);
        s1.show();
    }

}