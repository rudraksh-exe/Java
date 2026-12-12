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
    int area(int side)
    {
        return side * side;                                // square
    }

    int area(int length, int breadth)
    {
        return length * breadth;                           // rectangle
    }

    double area(double radius)
    {
        return 3.14 * radius * radius;                     // circle
    }
}

class P1_1_1
{
    public static void main(String[] args)
    {
        AreaCalc calc = new AreaCalc();
        System.out.println("Square: " + calc.area(4));
        System.out.println("Rectangle: " + calc.area(5, 3));
        System.out.println("Circle: " + calc.area(2.5));
    }
}
