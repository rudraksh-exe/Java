/*
 * P4  |  Fri 18 Dec 2026  |  pause at Telusko 13:12:10, after: Sealed classes
 *
 * WAP to calculate the area of a circle and a square for sealed abstract class Shape that
 * permits only Circle and Square, using var for local variables.
 *
 * Main class: P4
 */

abstract sealed class Shape permits Circle, Square
{
    abstract double area();
}

final class Circle extends Shape
{
    double radius;

    Circle(double radius)
    {
        this.radius = radius;
    }

    double area()
    {
        return 3.14 * radius * radius;
    }
}

final class Square extends Shape
{
    double side;

    Square(double side)
    {
        this.side = side;
    }

    double area()
    {
        return side * side;
    }
}

public class P4
{
    public static void main(String[] args)
    {
        var c = new Circle(5);
        var s = new Square(4);

        System.out.println("Area of Circle: " + c.area());
        System.out.println("Area of Square: " + s.area());
    }
}