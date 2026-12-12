/*
 * 1.1.6  |  Thu 10 Dec 2026  |  pause at Telusko 5:23:26, after: Constructors
 *
 * WAP to calculate the gross salary (basic + 20% DA) of two employees for class Employee using
 * a default constructor and a parameterized constructor.
 *
 * Main class: P1_1_6
 */
class Employee
{
    double basic;

    Employee()
    {
        basic = 10000;                                     // default salary
    }

    Employee(double basic)
    {
        this.basic = basic;
    }

    double gross()
    {
        return basic + basic * 20 / 100;                   // basic + 20% DA
    }
}

class P1_1_6
{
    public static void main(String[] args)
    {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee(25000);
        System.out.println("Gross salary of emp1: " + emp1.gross());
        System.out.println("Gross salary of emp2: " + emp2.gross());
    }
}
