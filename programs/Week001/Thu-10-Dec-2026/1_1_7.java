/*
 * 1.1.7  |  Thu 10 Dec 2026  |  pause at Telusko 5:41:43, after: static variable, method and block
 *
 * WAP to display college name and student details for class Student using static variable,
 * static block, static method and constructor.
 *
 * Main class: P1_1_7
 */
class Student
{
    static String college;
    int rollNo;
    String name;

    static
    {
        college = "K.J. Somaiya";                          // runs once when the class loads
    }

    Student(int rollNo, String name)
    {
        this.rollNo = rollNo;
        this.name = name;
    }

    static void showCollege()
    {
        System.out.println("College: " + college);
    }

    void show()
    {
        System.out.println(rollNo + " " + name);
    }
}

class P1_1_7
{
    public static void main(String[] args)
    {
        Student.showCollege();
        Student s1 = new Student(1, "Rudraksh");
        Student s2 = new Student(2, "Aditya");
        s1.show();
        s2.show();
    }
}
