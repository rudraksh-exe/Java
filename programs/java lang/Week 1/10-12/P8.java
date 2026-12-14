/*
 * P8  |  Thu 10 Dec 2026  |  pause at Telusko 6:31:55, after: Naming conventions · Inheritance: single, multilevel, multiple · this() and super()
 *
 * WAP to calculate a student's total and percentage through classes Learner, Marks and Result
 * using multilevel inheritance.
 *
 * Main class: P8
 */

package java_lang.week1.d10_12;
class Learner
{
    int marks1;
    public void setMarks1 (int marks1) 
    {
        this.marks1 = marks1;
    }
}
class Marks extends Learner
{
    int marks2;
    public void setMarks2(int marks2) 
    {
        this.marks2 = marks2;
    } 
}
class Result extends Marks
{
    double percentage;
    void calculate()
    {
        percentage = ((marks1 + marks2) / 200 ) *100 ;
    }
    double resultFinal()
    {
        return percentage;
    }
}

public class P8
{
    public static void main (String[] args)
    {
        Result obj = new Result();
        obj.setMarks1(85);
        obj.setMarks2(98);
        obj.calculate();
        obj.resultFinal();

    }
}