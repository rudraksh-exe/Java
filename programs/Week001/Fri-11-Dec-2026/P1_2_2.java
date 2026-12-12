/*
 * 1.2.2  |  Fri 11 Dec 2026  |  pause at Telusko 7:50:10, after: Abstract classes
 *
 * WAP to calculate the area of a circle and a rectangle for abstract class Shape using an
 * abstract method area().
 *
 * Main class: P1_2_2
 */

abstract class Shape
{
    abstract void area(int l,int b);
    abstract void area(int r);
}
class Calculate extends Shape
{
    final double pi = 3.14;
    void area (int l, int b)
    {
        System.out.println(l*b);
    }
    void area(int r)
    {
        System.out.println(pi*r*r);
    }
}
public class P1_2_2
{   
    public static void main(String[] args)
    {
        Calculate obj = new Calculate();
        obj.area(5);
        obj.area(3,4);
    }
}