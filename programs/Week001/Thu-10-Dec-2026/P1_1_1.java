/*
 * 1.1.1  |  Thu 10 Dec 2026  |  pause at Telusko 3:33:27, after: Methods and method overloading
 *
 * WAP to find the area of a square, a rectangle and a circle for class AreaCalc using method
 * overloading.
 *
 * Main class: P1_1_1
 */
class AreaCalc
{
    final double pi=3.14f;
    int accept(int s)
    {
        return s*s;
    }
    int accept(int l, int b)
    {
        return l*b;
    }
    double accept(double r)
    {
        return 3.14*r*r;
    }

}
public class P1_1_1
{
    public static void main (String[] args)
    {
        AreaCalc obj= new AreaCalc();
        obj.accept(3);
        obj.accept(4,5);
        obj.accept(5.3);
    }
}