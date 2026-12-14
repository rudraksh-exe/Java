/*
 * P6  |  Thu 10 Dec 2026  |  pause at Telusko 5:26:33, after: Constructors
 *
 * WAP to calculate the gross salary (basic + 20% DA) of two employees for class Employee using
 * a default constructor and a parameterized constructor.
 *
 * Main class: P6
 */

package java_lang.week1.d10_12;
class Employee
{
    private double salary;
    private double da;
    private double fsalary;
    Employee()
    {
        fsalary = (salary * da ) / 100;
    }
    Employee(int salary , double da)
    {
        fsalary = (salary * da )/ 100;
    }

}
public class P6
{   public static void main (String [] args )
    {
        Employee obj = new Employee(5000 , 20);
    
        Employee obj2 = new Employee();
    }
    
}